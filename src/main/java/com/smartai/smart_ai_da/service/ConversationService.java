package com.smartai.smart_ai_da.service;

import com.smartai.smart_ai_da.model.Conversation;
import com.smartai.smart_ai_da.model.User;
import com.smartai.smart_ai_da.repository.ConversationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
public class ConversationService {
    @Autowired
    private ConversationRepository conversationRepository;
    
    public Conversation create(Conversation conversation) {
        conversation.setCreatedAt(new Date());
        conversation.setUpdatedAt(new Date());
        return conversationRepository.save(conversation);
    }
    
    public Conversation findById(Long id) {
        return conversationRepository.findById(id).orElse(null);
    }
    
    public List<Conversation> findByUser(User user) {
        return conversationRepository.findByUser(user);
    }
    
    public Conversation update(Conversation conversation) {
        conversation.setUpdatedAt(new Date());
        return conversationRepository.save(conversation);
    }
    
    public void delete(Long id) {
        conversationRepository.deleteById(id);
    }
}