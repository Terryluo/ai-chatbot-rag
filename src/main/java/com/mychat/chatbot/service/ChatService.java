package com.mychat.chatbot.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.mychat.chatbot.ai.HuggingFaceClient;
import com.mychat.chatbot.entity.Message;
import com.mychat.chatbot.entity.Role;

@Service
public class ChatService {

	private final ConversationService conversationService;
	private final HuggingFaceClient huggingFaceClient;
	private final RagService ragService;
	private final OpenNlpService openNlpService;

	public ChatService(ConversationService conversationService,
			HuggingFaceClient huggingFaceClient,
			RagService ragService,
			OpenNlpService openNlpService) {
		this.conversationService = conversationService;
		this.huggingFaceClient = huggingFaceClient;
		this.ragService = ragService;
		this.openNlpService = openNlpService;
	}

	public String chat(Long conversationId, String userMessage) {

		// Save user message
		conversationService.saveMessage(conversationId, Role.USER, userMessage);

		// Retrieve history
		List<Message> history = conversationService.getHistory(conversationId);

		// Retrieve knowledge (RAG)
		List<String> tokens = openNlpService.findKeyTokens(userMessage);
		String knowledge = ragService.retrieveContext(tokens);

		// Build prompt
		List<Map<String, String>> messages = new ArrayList<>();
		messages.add(Map.of(
				"role", Role.SYSTEM.name().toLowerCase(),
				"content", "Use the following knowledge: " + knowledge + ". If there is no knowledge just use your own knowledge base."
			));
		for (Message m : history) {
			messages.add(Map.of(
				"role", m.getRole().name().toLowerCase(),
				"content", m.getContent()
			));
		}

		// Call Hugging Face
		String response = huggingFaceClient.generate(messages);

		// Save assistant message
		conversationService.saveMessage(conversationId, Role.ASSISTANT, response);

		return response;
	}
}
