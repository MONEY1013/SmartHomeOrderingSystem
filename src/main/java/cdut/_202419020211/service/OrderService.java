package cdut._202419020211.service;

import cdut._202419020211.common.PageResult;
import cdut._202419020211.entity.OrderTask;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

public interface OrderService extends IService<OrderTask> {

    OrderTask createOrder(Long currentUserId, Long familyId, String title, String remark);

    void addItem(Long currentUserId, Long orderId, Long dishId, Integer num, String remark);

    void removeItem(Long currentUserId, Long orderId, Long dishId);

    Map<String, Object> getOrderDetail(Long orderId);

    PageResult<OrderTask> getOrderList(Long familyId, int pageNum, int pageSize);

    void pushOrder(Long currentUserId, Long orderId);

    void confirmAttend(Long currentUserId, Long orderId, Integer isAttend);

    void lockOrder(Long currentUserId, Long orderId);

    OrderTask copyOrder(Long currentUserId, Long orderId);
}