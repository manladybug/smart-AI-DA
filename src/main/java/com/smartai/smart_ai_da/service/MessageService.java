package com.smartai.smart_ai_da.service;

import com.smartai.smart_ai_da.model.Message;
import com.smartai.smart_ai_da.model.Conversation;
import com.smartai.smart_ai_da.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
public class MessageService {
    @Autowired
    private MessageRepository messageRepository;
    
    public Message create(Message message) {
        message.setCreatedAt(new Date());
        return messageRepository.save(message);
    }
    
    public Message findById(Long id) {
        return messageRepository.findById(id).orElse(null);
    }
    
    public List<Message> findByConversation(Conversation conversation) {
        return messageRepository.findByConversation(conversation);
    }
    
    public void delete(Long id) {
        messageRepository.deleteById(id);
    }
}