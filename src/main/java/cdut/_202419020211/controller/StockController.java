package cdut._202419020211.controller;

import cdut._202419020211.common.PageResult;
import cdut._202419020211.common.Result;
import cdut._202419020211.entity.StockItem;
import cdut._202419020211.service.StockService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/stock")
@RequiredArgsConstructor
@Tag(name = "库存管理")
public class StockController {

    private final StockService stockService;

    @Operation(summary = "获取库存列表")
    @GetMapping("/list")
    public Result<PageResult<StockItem>> getStockList(@RequestParam Long familyId,
                                                      @RequestParam(defaultValue = "1") int pageNum,
                                                      @RequestParam(defaultValue = "20") int pageSize,
                                                      @RequestParam(required = false) String keyword) {
        return Result.success(stockService.getStockList(familyId, pageNum, pageSize, keyword));
    }

    @Operation(summary = "添加库存")
    @PostMapping("/add")
    public Result<Void> addStock(@RequestBody Map<String, Object> params) {
        Long familyId = ((Number) params.get("familyId")).longValue();
        String materialName = (String) params.get("materialName");
        Integer num = ((Number) params.get("num")).intValue();
        String unit = (String) params.get("unit");
        String expireTime = (String) params.get("expireTime");
        stockService.addStock(familyId, materialName, num, unit, expireTime);
        return Result.success();
    }

    @Operation(summary = "更新库存")
    @PostMapping("/update")
    public Result<Void> updateStock(@RequestBody Map<String, Object> params) {
        Long stockId = ((Number) params.get("stockId")).longValue();
        Integer num = ((Number) params.get("num")).intValue();
        String expireTime = (String) params.get("expireTime");
        stockService.updateStock(stockId, num, expireTime);
        return Result.success();
    }

    @Operation(summary = "删除库存")
    @PostMapping("/delete")
    public Result<Void> deleteStock(@RequestBody Map<String, Object> params) {
        Long stockId = ((Number) params.get("stockId")).longValue();
        stockService.deleteStock(stockId);
        return Result.success();
    }
}
