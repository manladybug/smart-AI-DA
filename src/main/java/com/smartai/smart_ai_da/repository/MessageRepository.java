package com.smartai.smart_ai_da.repository;

import com.smartai.smart_ai_da.model.Message;
import com.smartai.smart_ai_da.model.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByConversation(Conversation conversation);
}