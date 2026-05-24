package cdut._202419020211.controller;

import cdut._202419020211.common.Result;
import cdut._202419020211.service.AiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
@Tag(name = "AI智能服务")
public class AiController {

    private final AiService aiService;

    @Operation(summary = "AI智能生成点餐推荐")
    @PostMapping("/order/generate")
    @SuppressWarnings("unchecked")
    public Result<Map<String, Object>> generateOrder(@RequestBody Map<String, Object> params) {
        String prompt = (String) params.get("prompt");
        Long familyId = ((Number) params.get("familyId")).longValue();
        List<String> allergyList = params.get("allergyList") != null ? (List<String>) params.get("allergyList") : null;
        return Result.success(aiService.generateOrder(prompt, familyId, allergyList));
    }

    @Operation(summary = "AI食谱查询")
    @GetMapping("/recipe/query")
    public Result<Map<String, Object>> queryRecipe(@RequestParam String dishName,
                                                   @RequestParam(required = false) Long familyId,
                                                   @RequestParam(required = false) String difficulty) {
        return Result.success(aiService.queryRecipe(dishName, familyId, difficulty));
    }

    @Operation(summary = "AI Agent对话")
    @PostMapping("/agent/chat")
    public Result<Map<String, Object>> agentChat(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                                 @RequestBody Map<String, Object> params) {
        String query = (String) params.get("query");
        Long familyId = params.get("familyId") != null ? ((Number) params.get("familyId")).longValue() : null;
        String sessionId = (String) params.get("sessionId");
        return Result.success(aiService.agentChat(query, familyId, currentUserId, sessionId));
    }

    @Operation(summary = "AI健康分析")
    @PostMapping("/health/analyze")
    public Result<Map<String, Object>> healthAnalyze(@RequestBody Map<String, Object> params) {
        Long familyId = ((Number) params.get("familyId")).longValue();
        String timeRange = (String) params.get("timeRange");
        return Result.success(aiService.healthAnalyze(familyId, timeRange));
    }

    @Operation(summary = "AI食谱适配")
    @PostMapping("/recipe/adapt")
    @SuppressWarnings("unchecked")
    public Result<Map<String, Object>> adaptRecipe(@RequestBody Map<String, Object> params) {
        Long recipeId = ((Number) params.get("recipeId")).longValue();
        List<String> stockList = params.get("stockList") != null ? (List<String>) params.get("stockList") : null;
        List<String> kitchenTool = params.get("kitchenTool") != null ? (List<String>) params.get("kitchenTool") : null;
        return Result.success(aiService.adaptRecipe(recipeId, stockList, kitchenTool));
    }
}
