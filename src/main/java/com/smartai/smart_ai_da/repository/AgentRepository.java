package com.smartai.smart_ai_da.repository;

import com.smartai.smart_ai_da.model.Agent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgentRepository extends JpaRepository<Agent, Long> {
}