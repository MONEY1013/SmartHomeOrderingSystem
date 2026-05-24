package cdut._202419020211.service;

import cdut._202419020211.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

public interface UserService extends IService<User> {

    Map<String, Object> loginByWxMini(String code);

    void sendSmsCode(String phone);

    Map<String, Object> loginByPhone(String phone, String smsCode);

    User getUserInfo(Long userId);

    void updateUserInfo(Long userId, String nickName, String avatarUrl, Integer gender, String birthday);

    void updateAllergy(Long userId, String allergyList, String tabooList, String preference);

    void logout(Long userId);

    void register(String phone, String smsCode, String nickName);
}