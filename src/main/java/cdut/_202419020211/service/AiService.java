package cdut._202419020211.service;

import java.util.List;
import java.util.Map;

public interface AiService {

    Map<String, Object> generateOrder(String prompt, Long familyId, List<String> allergyList);

    Map<String, Object> queryRecipe(String dishName, Long familyId, String difficulty);

    Map<String, Object> agentChat(String query, Long familyId, Long currentUserId, String sessionId);

    Map<String, Object> healthAnalyze(Long familyId, String timeRange);

    Map<String, Object> adaptRecipe(Long recipeId, List<String> stockList, List<String> kitchenTool);
}