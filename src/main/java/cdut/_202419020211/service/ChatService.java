package cdut._202419020211.service;

import cdut._202419020211.common.PageResult;
import cdut._202419020211.entity.ChatMessage;
import com.baomidou.mybatisplus.extension.service.IService;

public interface ChatService extends IService<ChatMessage> {

    PageResult<ChatMessage> getHistory(Long familyId, int pageNum, int pageSize);

    void sendMessage(Long currentUserId, Long familyId, Integer msgType, String content, String imgUrl);
}