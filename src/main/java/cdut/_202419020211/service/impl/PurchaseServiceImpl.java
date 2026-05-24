package cdut._202419020211.service.impl;

import cdut._202419020211.entity.OrderItem;
import cdut._202419020211.mapper.OrderItemMapper;
import cdut._202419020211.service.PurchaseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class PurchaseServiceImpl extends ServiceImpl<OrderItemMapper, OrderItem> implements PurchaseService {

    @Override
    public List<Map<String, Object>> getPurchaseList(Long orderId) {
        // TODO: 实现获取采购清单逻辑
        // 1. 查询点餐单已确认参加的成员
        // 2. 汇总所有已点菜品的食材用量
        // 3. 对比库存，计算需要采购的食材和数量
        return new ArrayList<>();
    }
}