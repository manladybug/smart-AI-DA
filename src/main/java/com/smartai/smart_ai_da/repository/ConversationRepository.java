package com.smartai.smart_ai_da.repository;

import com.smartai.smart_ai_da.model.Conversation;
import com.smartai.smart_ai_da.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {
    List<Conversation> findByUser(User user);
}