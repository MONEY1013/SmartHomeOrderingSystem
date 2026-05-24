package cdut._202419020211.controller;

import cdut._202419020211.common.PageResult;
import cdut._202419020211.common.Result;
import cdut._202419020211.entity.OrderTask;
import cdut._202419020211.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
@Tag(name = "点餐管理")
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "创建点餐单")
    @PostMapping("/dish/create")
    public Result<OrderTask> createOrder(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                         @RequestBody Map<String, Object> params) {
        Long familyId = ((Number) params.get("familyId")).longValue();
        String title = (String) params.get("title");
        String remark = (String) params.get("remark");
        return Result.success(orderService.createOrder(currentUserId, familyId, title, remark));
    }

    @Operation(summary = "添加菜品到点餐单")
    @PostMapping("/dish/addItem")
    public Result<Void> addItem(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                @RequestBody Map<String, Object> params) {
        Long orderId = ((Number) params.get("orderId")).longValue();
        Long dishId = ((Number) params.get("dishId")).longValue();
        Integer num = params.get("num") != null ? ((Number) params.get("num")).intValue() : 1;
        String remark = (String) params.get("remark");
        orderService.addItem(currentUserId, orderId, dishId, num, remark);
        return Result.success();
    }

    @Operation(summary = "从点餐单移除菜品")
    @PostMapping("/dish/removeItem")
    public Result<Void> removeItem(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                   @RequestBody Map<String, Object> params) {
        Long orderId = ((Number) params.get("orderId")).longValue();
        Long dishId = ((Number) params.get("dishId")).longValue();
        orderService.removeItem(currentUserId, orderId, dishId);
        return Result.success();
    }

    @Operation(summary = "获取点餐单详情")
    @GetMapping("/dish/detail")
    public Result<Map<String, Object>> getOrderDetail(@RequestParam Long orderId) {
        return Result.success(orderService.getOrderDetail(orderId));
    }

    @Operation(summary = "获取点餐单列表")
    @GetMapping("/dish/list")
    public Result<PageResult<OrderTask>> getOrderList(@RequestParam Long familyId,
                                                      @RequestParam(defaultValue = "1") int pageNum,
                                                      @RequestParam(defaultValue = "10") int pageSize) {
        return Result.success(orderService.getOrderList(familyId, pageNum, pageSize));
    }

    @Operation(summary = "推送点餐单")
    @PostMapping("/dish/push")
    public Result<Void> pushOrder(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                  @RequestBody Map<String, Object> params) {
        Long orderId = ((Number) params.get("orderId")).longValue();
        orderService.pushOrder(currentUserId, orderId);
        return Result.success();
    }

    @Operation(summary = "确认参与点餐")
    @PostMapping("/dish/confirm")
    public Result<Void> confirmAttend(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                      @RequestBody Map<String, Object> params) {
        Long orderId = ((Number) params.get("orderId")).longValue();
        Integer isAttend = ((Number) params.get("isAttend")).intValue();
        orderService.confirmAttend(currentUserId, orderId, isAttend);
        return Result.success();
    }

    @Operation(summary = "锁定点餐单")
    @PostMapping("/dish/lock")
    public Result<Void> lockOrder(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                  @RequestBody Map<String, Object> params) {
        Long orderId = ((Number) params.get("orderId")).longValue();
        orderService.lockOrder(currentUserId, orderId);
        return Result.success();
    }

    @Operation(summary = "复制点餐单")
    @PostMapping("/dish/copy")
    public Result<OrderTask> copyOrder(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                       @RequestBody Map<String, Object> params) {
        Long orderId = ((Number) params.get("orderId")).longValue();
        return Result.success(orderService.copyOrder(currentUserId, orderId));
    }
}
