package com.smartai.smart_ai_da.controller;

import com.smartai.smart_ai_da.model.Agent;
import com.smartai.smart_ai_da.service.AgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/agents")
public class AgentController {
    @Autowired
    private AgentService agentService;
    
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Agent agent) {
        Agent savedAgent = agentService.create(agent);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAgent);
    }
    
    @GetMapping
    public ResponseEntity<?> findAll() {
        List<Agent> agents = agentService.findAll();
        return ResponseEntity.ok(agents);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        Agent agent = agentService.findById(id);
        if (agent == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(agent);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Agent agent) {
        Agent existingAgent = agentService.findById(id);
        if (existingAgent == null) {
            return ResponseEntity.notFound().build();
        }
        agent.setId(id);
        Agent updatedAgent = agentService.update(agent);
        return ResponseEntity.ok(updatedAgent);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Agent agent = agentService.findById(id);
        if (agent == null) {
            return ResponseEntity.notFound().build();
        }
        agentService.delete(id);
        return ResponseEntity.ok().build();
    }
}