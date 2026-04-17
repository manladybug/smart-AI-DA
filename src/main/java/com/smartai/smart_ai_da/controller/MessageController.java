package com.smartai.smart_ai_da.controller;

import com.smartai.smart_ai_da.model.Conversation;
import com.smartai.smart_ai_da.model.Message;
import com.smartai.smart_ai_da.model.User;
import com.smartai.smart_ai_da.service.ConversationService;
import com.smartai.smart_ai_da.service.MessageService;
import com.smartai.smart_ai_da.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    @Autowired
    private MessageService messageService;
    
    @Autowired
    private ConversationService conversationService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Message message) {
        Conversation conversation = conversationService.findById(message.getConversation().getId());
        if (conversation == null) {
            return ResponseEntity.notFound().build();
        }
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userService.findByUsername(userDetails.getUsername());
        if (!conversation.getUser().getId().equals(user.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You don't have access to this conversation");
        }
        Message savedMessage = messageService.create(message);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMessage);
    }
    
    @GetMapping("/conversation/{conversationId}")
    public ResponseEntity<?> findByConversation(@PathVariable Long conversationId) {
        Conversation conversation = conversationService.findById(conversationId);
        if (conversation == null) {
            return ResponseEntity.notFound().build();
        }
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userService.findByUsername(userDetails.getUsername());
        if (!conversation.getUser().getId().equals(user.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You don't have access to this conversation");
        }
        List<Message> messages = messageService.findByConversation(conversation);
        return ResponseEntity.ok(messages);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Message message = messageService.findById(id);
        if (message == null) {
            return ResponseEntity.notFound().build();
        }
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userService.findByUsername(userDetails.getUsername());
        if (!message.getConversation().getUser().getId().equals(user.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You don't have access to this message");
        }
        messageService.delete(id);
        return ResponseEntity.ok().build();
    }
}