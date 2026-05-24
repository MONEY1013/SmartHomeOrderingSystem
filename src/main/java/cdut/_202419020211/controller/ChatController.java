package cdut._202419020211.controller;

import cdut._202419020211.common.PageResult;
import cdut._202419020211.common.Result;
import cdut._202419020211.entity.ChatMessage;
import cdut._202419020211.service.ChatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@Tag(name = "聊天管理")
public class ChatController {

    private final ChatService chatService;

    @Operation(summary = "获取聊天历史记录")
    @GetMapping("/history/list")
    public Result<PageResult<ChatMessage>> getHistory(@RequestParam Long familyId,
                                                      @RequestParam(defaultValue = "1") int pageNum,
                                                      @RequestParam(defaultValue = "20") int pageSize) {
        return Result.success(chatService.getHistory(familyId, pageNum, pageSize));
    }

    @Operation(summary = "发送聊天消息")
    @PostMapping("/send")
    public Result<Void> sendMessage(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                    @RequestBody Map<String, Object> params) {
        Long familyId = ((Number) params.get("familyId")).longValue();
        Integer msgType = ((Number) params.get("msgType")).intValue();
        String content = (String) params.get("content");
        String imgUrl = (String) params.get("imgUrl");
        chatService.sendMessage(currentUserId, familyId, msgType, content, imgUrl);
        return Result.success();
    }
}
