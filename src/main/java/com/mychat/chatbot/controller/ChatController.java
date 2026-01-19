package com.mychat.chatbot.controller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.mychat.chatbot.entity.Conversation;
import com.mychat.chatbot.entity.Message;
import com.mychat.chatbot.service.ChatService;
import com.mychat.chatbot.service.ConversationService;
import com.mychat.chatbot.service.RagService;

@RestController
@RequestMapping("/chat")
public class ChatController {

	private final ChatService chatService;
	private final ConversationService conversationService;
	private final RagService ragService;
	
	public ChatController(ChatService chatService,
			ConversationService conversationService,
			RagService ragService) {
		this.chatService = chatService;
		this.conversationService = conversationService;
		this.ragService = ragService;
	}

	@PostMapping("/start")
	public Long startConversation() {
		return conversationService.createConversation();
	}

	@PostMapping("/{conversationId}")
	public String chat(@PathVariable Long conversationId, @RequestBody String message) {
		return chatService.chat(conversationId, message);
	}

	@GetMapping("/history/{conversationId}")
	@ResponseBody
	public List<Message> history(@PathVariable Long conversationId) {
		return conversationService.getHistory(conversationId);
	}

	@GetMapping("/conversationId")
	@ResponseBody
	public List<Conversation> getConversationId() {
		return conversationService.getConversationId();
	}

	@PostMapping("/knowledge/upload")
	public void upload(@RequestParam("file") MultipartFile file) throws IOException {
		String content = new String(file.getBytes(), StandardCharsets.UTF_8);
		ragService.upload(content);
	}
}
