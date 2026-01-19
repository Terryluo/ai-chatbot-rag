package com.mychat.chatbot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mychat.chatbot.entity.Conversation;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {}
