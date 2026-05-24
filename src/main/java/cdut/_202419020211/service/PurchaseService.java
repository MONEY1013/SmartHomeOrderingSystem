package cdut._202419020211.service;

import cdut._202419020211.entity.OrderItem;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface PurchaseService extends IService<OrderItem> {

    List<Map<String, Object>> getPurchaseList(Long orderId);
}