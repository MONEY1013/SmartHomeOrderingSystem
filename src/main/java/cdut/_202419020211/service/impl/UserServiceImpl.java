package cdut._202419020211.service.impl;

import cdut._202419020211.common.exception.BusinessException;
import cdut._202419020211.entity.User;
import cdut._202419020211.mapper.UserMapper;
import cdut._202419020211.service.UserService;
import cdut._202419020211.util.JwtUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;
    @Resource
    private RedisTemplate<String, String> redisTemplate;

    @Override
    public Map<String, Object> loginByWxMini(String code) {
        // TODO: 实现微信小程序登录逻辑
        // 1. 使用code调用微信API获取openId
        // 2. 根据openId查找或创建用户
        // 3. 生成JWT Token
        // 4. 返回token和用户信息
        return new HashMap<>();
    }

    /**
     * 发送短信验证码
     * @param phone 手机号
     */
    @Override
    public void sendSmsCode(String phone) {
        // 发送短信验证码
        // 1. 随机生成验证码
        String smsCode = RandomStringUtils.randomNumeric(6);
        log.info("smsCode:{}", smsCode);
        // 2. 将验证码存入Redis，手机号作为key，验证码作为value，过期时间为5分钟
        redisTemplate.opsForValue().set(phone, smsCode, 5, TimeUnit.MINUTES);
        // 3. TODO 调用短信验证码接口，发送短信验证码到手机号
    }

    @Override
    public Map<String, Object> loginByPhone(String phone, String smsCode) {
        // 1. 从Redis中获取验证码
        String cachedSmsCode = redisTemplate.opsForValue().get(phone);
        if (cachedSmsCode == null || !cachedSmsCode.equals(smsCode)) {
            throw new BusinessException(400, "验证码错误");
        }
        User user = userMapper.selectByPhone(phone);
        // 2. 验证码正确，生成Token
        String token = jwtUtil.generateToken(user.getUserId());
        // 删除Redis中的验证码，防止重复登录
        redisTemplate.delete(phone);
        // 3. 将Token存入Redis，Token作为key，用户信息作为value，过期时间为1小时
        redisTemplate.opsForHash().put(token, "user", user);
        redisTemplate.expire(token, 1, TimeUnit.HOURS);
        // 4. 返回Token和用户信息
        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("userId", user.getUserId());
        response.put("nickName", user.getNickName());
        response.put("avatarUrl", user.getAvatarUrl());
        response.put("gender", user.getGender());
        response.put("birthday", user.getBirthday());
        response.put("phone", user.getPhone());
        response.put("allergyList", user.getAllergyList());
        response.put("tabooList", user.getTabooList());
        response.put("preference", user.getPreference());
        response.put("createTime", user.getCreateTime());
        response.put("updateTime", user.getUpdateTime());
        return response;
    }

    @Override
    public User getUserInfo(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }
        return user;
    }

    @Override
    public void updateUserInfo(Long userId, String nickName, String avatarUrl, Integer gender, String birthday) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }
        if (nickName != null) user.setNickName(nickName);
        if (avatarUrl != null) user.setAvatarUrl(avatarUrl);
        if (gender != null) user.setGender(gender);
        if (birthday != null) user.setBirthday(birthday);
        userMapper.updateById(user);
    }

    @Override
    public void updateAllergy(Long userId, String allergyList, String tabooList, String preference) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }
        if (allergyList != null) user.setAllergyList(allergyList);
        if (tabooList != null) user.setTabooList(tabooList);
        if (preference != null) user.setPreference(preference);
        userMapper.updateById(user);
    }

    @Override
    public void logout(Long userId) {
        // 1. 删除Redis中的Token缓存
        redisTemplate.delete(jwtUtil.generateToken(userId));
    }

    @Override
    public void register(String phone, String smsCode, String nickName) {
        // 实现注册业务逻辑
        // 1. 校验验证码
        String cachedSmsCode = redisTemplate.opsForValue().get(phone);
        if (cachedSmsCode == null || !cachedSmsCode.equals(smsCode)) {
            throw new BusinessException(400, "验证码错误");
        }
        // 2. 检查手机号是否已注册
        User existingUser = userMapper.selectByPhone(phone);
        if (existingUser != null) {
            throw new BusinessException(400, "手机号已注册");
        }
        // 3. 创建用户并保存到数据库
        User user = new User();
        user.setPhone(phone);
        user.setNickName(nickName);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        userMapper.insert(user);
    }
}
