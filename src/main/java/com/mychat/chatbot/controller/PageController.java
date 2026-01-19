package com.mychat.chatbot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

	@GetMapping("/")
	public String home() {
		return "chat";   // maps to /WEB-INF/views/chat.jsp
	}
	
	@GetMapping("/chat-ui")
	public String chatPage() {
		return "chat";
	}
}
