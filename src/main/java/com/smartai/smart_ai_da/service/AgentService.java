package com.smartai.smart_ai_da.service;

import com.smartai.smart_ai_da.model.Agent;
import com.smartai.smart_ai_da.repository.AgentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AgentService {
    @Autowired
    private AgentRepository agentRepository;
    
    public Agent create(Agent agent) {
        return agentRepository.save(agent);
    }
    
    public Agent findById(Long id) {
        return agentRepository.findById(id).orElse(null);
    }
    
    public List<Agent> findAll() {
        return agentRepository.findAll();
    }
    
    public Agent update(Agent agent) {
        return agentRepository.save(agent);
    }
    
    public void delete(Long id) {
        agentRepository.deleteById(id);
    }
}