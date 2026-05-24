package cdut._202419020211.service.impl;

import cdut._202419020211.common.PageResult;
import cdut._202419020211.entity.ChatMessage;
import cdut._202419020211.mapper.ChatMessageMapper;
import cdut._202419020211.service.ChatService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl extends ServiceImpl<ChatMessageMapper, ChatMessage> implements ChatService {

    @Override
    public PageResult<ChatMessage> getHistory(Long familyId, int pageNum, int pageSize) {
        // TODO: 实现获取聊天历史记录逻辑
        // 根据familyId分页查询ChatMessage，按发送时间倒序
        return PageResult.empty();
    }

    @Override
    public void sendMessage(Long currentUserId, Long familyId, Integer msgType, String content, String imgUrl) {
        // TODO: 实现发送聊天消息逻辑
        // 1. 创建ChatMessage记录
        // 2. 通过WebSocket推送给家庭其他成员
    }
}