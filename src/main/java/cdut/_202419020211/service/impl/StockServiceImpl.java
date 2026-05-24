package cdut._202419020211.service.impl;

import cdut._202419020211.common.PageResult;
import cdut._202419020211.entity.StockItem;
import cdut._202419020211.mapper.StockMapper;
import cdut._202419020211.service.StockService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class StockServiceImpl extends ServiceImpl<StockMapper, StockItem> implements StockService {

    @Override
    public PageResult<StockItem> getStockList(Long familyId, int pageNum, int pageSize, String keyword) {
        // TODO: 实现获取家庭食材库存列表逻辑
        // 1. 根据familyId分页查询StockItem
        // 2. 支持keyword模糊搜索食材名称
        // 3. 按过期时间排序（临期优先）
        return PageResult.empty();
    }

    @Override
    public void addStock(Long familyId, String materialName, Integer num, String unit, String expireTime) {
        // TODO: 实现添加食材库存逻辑
        // 如果同名食材已存在则累加数量，否则新增StockItem
    }

    @Override
    public void updateStock(Long stockId, Integer num, String expireTime) {
        // TODO: 实现更新食材库存逻辑
        // 更新数量和保质期
    }

    @Override
    public void deleteStock(Long stockId) {
        // TODO: 实现删除食材库存逻辑
    }
}