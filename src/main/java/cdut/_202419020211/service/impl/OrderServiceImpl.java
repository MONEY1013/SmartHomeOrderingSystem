package cdut._202419020211.service.impl;

import cdut._202419020211.common.PageResult;
import cdut._202419020211.entity.OrderTask;
import cdut._202419020211.mapper.OrderTaskMapper;
import cdut._202419020211.service.OrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderTaskMapper, OrderTask> implements OrderService {

    @Override
    public OrderTask createOrder(Long currentUserId, Long familyId, String title, String remark) {
        // TODO: 实现创建点餐任务逻辑
        // 1. 创建OrderTask记录
        // 2. 设置状态为"进行中"
        return new OrderTask();
    }

    @Override
    public void addItem(Long currentUserId, Long orderId, Long dishId, Integer num, String remark) {
        // TODO: 实现添加菜品到点餐单逻辑
        // 1. 检查点餐单是否已锁定
        // 2. 如果已存在该菜品则累加数量，否则新增OrderItem
    }

    @Override
    public void removeItem(Long currentUserId, Long orderId, Long dishId) {
        // TODO: 实现从点餐单移除菜品逻辑
        // 1. 验证是否是当前用户添加的菜品
        // 2. 删除OrderItem记录
    }

    @Override
    public Map<String, Object> getOrderDetail(Long orderId) {
        // TODO: 实现获取点餐单详情逻辑
        // 1. 查询OrderTask基本信息
        // 2. 查询已点菜品列表（关联Dish表获取菜品名称）
        // 3. 查询已确认/未确认成员列表
        return new HashMap<>();
    }

    @Override
    public PageResult<OrderTask> getOrderList(Long familyId, int pageNum, int pageSize) {
        // TODO: 实现获取点餐单列表逻辑
        // 根据familyId分页查询OrderTask列表，按创建时间倒序
        return PageResult.empty();
    }

    @Override
    public void pushOrder(Long currentUserId, Long orderId) {
        // TODO: 实现推送点餐单逻辑
        // 1. 通过WebSocket/消息通知家庭所有成员
        // 2. 更新点餐单状态为"已推送"
    }

    @Override
    public void confirmAttend(Long currentUserId, Long orderId, Integer isAttend) {
        // TODO: 实现确认参与点餐逻辑
        // 1. 创建或更新MemberConfirm记录
        // isAttend=1表示参加，isAttend=0表示不参加
    }

    @Override
    public void lockOrder(Long currentUserId, Long orderId) {
        // TODO: 实现锁定点餐单逻辑
        // 1. 验证操作者是否是管理员
        // 2. 更新点餐单状态为"已锁定"
        // 3. 自动生成采购清单（合并相同食材的用量）
    }

    @Override
    public OrderTask copyOrder(Long currentUserId, Long orderId) {
        // TODO: 实现复制点餐单逻辑
        // 1. 复制原OrderTask信息创建新记录
        // 2. 复制原OrderItem列表到新点餐单
        return new OrderTask();
    }
}