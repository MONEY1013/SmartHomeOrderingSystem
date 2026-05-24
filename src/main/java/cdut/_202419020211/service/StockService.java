package cdut._202419020211.service;

import cdut._202419020211.common.PageResult;
import cdut._202419020211.entity.StockItem;
import com.baomidou.mybatisplus.extension.service.IService;

public interface StockService extends IService<StockItem> {

    PageResult<StockItem> getStockList(Long familyId, int pageNum, int pageSize, String keyword);

    void addStock(Long familyId, String materialName, Integer num, String unit, String expireTime);

    void updateStock(Long stockId, Integer num, String expireTime);

    void deleteStock(Long stockId);
}