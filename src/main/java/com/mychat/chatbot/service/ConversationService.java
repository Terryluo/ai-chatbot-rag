package com.mychat.chatbot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mychat.chatbot.entity.Conversation;
import com.mychat.chatbot.entity.Message;
import com.mychat.chatbot.entity.Role;
import com.mychat.chatbot.repository.ConversationRepository;
import com.mychat.chatbot.repository.MessageRepository;

@Service
public class ConversationService {

	private final ConversationRepository conversationRepo;
	private final MessageRepository messageRepo;
	
	public ConversationService(
		ConversationRepository conversationRepo,
		MessageRepository messageRepo
	) {
		this.conversationRepo = conversationRepo;
		this.messageRepo = messageRepo;
	}
	
	public Long createConversation() {
		return conversationRepo.save(new Conversation()).getId();
	}
	
	public void saveMessage(Long conversationId, Role role, String content) {
		Message msg = new Message();
		msg.setConversationId(conversationId);
		msg.setRole(role);
		msg.setContent(content);
		messageRepo.save(msg);
	}
	
	public List<Message> getHistory(Long conversationId) {
		return messageRepo.findByConversationIdOrderByCreatedAtAsc(conversationId);
	}

	public List<Conversation> getConversationId() {
		return conversationRepo.findAll();
	}
}
