package com.smartai.smart_ai_da.controller;

import com.smartai.smart_ai_da.model.Conversation;
import com.smartai.smart_ai_da.model.User;
import com.smartai.smart_ai_da.service.ConversationService;
import com.smartai.smart_ai_da.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/conversations")
public class ConversationController {
    @Autowired
    private ConversationService conversationService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Conversation conversation) {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userService.findByUsername(userDetails.getUsername());
        conversation.setUser(user);
        Conversation savedConversation = conversationService.create(conversation);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedConversation);
    }
    
    @GetMapping
    public ResponseEntity<?> findAll() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userService.findByUsername(userDetails.getUsername());
        List<Conversation> conversations = conversationService.findByUser(user);
        return ResponseEntity.ok(conversations);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        Conversation conversation = conversationService.findById(id);
        if (conversation == null) {
            return ResponseEntity.notFound().build();
        }
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userService.findByUsername(userDetails.getUsername());
        if (!conversation.getUser().getId().equals(user.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You don't have access to this conversation");
        }
        return ResponseEntity.ok(conversation);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Conversation conversation) {
        Conversation existingConversation = conversationService.findById(id);
        if (existingConversation == null) {
            return ResponseEntity.notFound().build();
        }
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userService.findByUsername(userDetails.getUsername());
        if (!existingConversation.getUser().getId().equals(user.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You don't have access to this conversation");
        }
        conversation.setId(id);
        conversation.setUser(user);
        Conversation updatedConversation = conversationService.update(conversation);
        return ResponseEntity.ok(updatedConversation);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Conversation conversation = conversationService.findById(id);
        if (conversation == null) {
            return ResponseEntity.notFound().build();
        }
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userService.findByUsername(userDetails.getUsername());
        if (!conversation.getUser().getId().equals(user.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You don't have access to this conversation");
        }
        conversationService.delete(id);
        return ResponseEntity.ok().build();
    }
}