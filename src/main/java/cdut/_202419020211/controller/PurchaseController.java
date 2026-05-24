package cdut._202419020211.controller;

import cdut._202419020211.common.Result;
import cdut._202419020211.service.PurchaseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/purchase")
@RequiredArgsConstructor
@Tag(name = "采购管理")
public class PurchaseController {

    private final PurchaseService purchaseService;

    @Operation(summary = "获取采购清单")
    @GetMapping("/list")
    public Result<List<Map<String, Object>>> getPurchaseList(@RequestParam Long orderId) {
        return Result.success(purchaseService.getPurchaseList(orderId));
    }
}
