package com.mychat.chatbot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mychat.chatbot.entity.KnowledgeEntity;

public interface KnowledgeRepository extends JpaRepository<KnowledgeEntity, Long> {

    @Query("""
        SELECT k FROM KnowledgeEntity k
        WHERE k.content LIKE %:query%
    """)
    List<KnowledgeEntity> search(@Param("query") String query);
}
