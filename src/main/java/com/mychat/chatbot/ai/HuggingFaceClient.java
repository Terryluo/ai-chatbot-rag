package com.mychat.chatbot.ai;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class HuggingFaceClient {

	private final WebClient webClient;
	private final ObjectMapper objectMapper = new ObjectMapper();

	@Value("${huggingface.api.token}")
	private String apiToken;

	@Value("${huggingface.model}")
	private String model;

	public HuggingFaceClient(WebClient webClient) {
		this.webClient = webClient;
	}

	public String generate(List<Map<String, String>> messages) {

		Map<String, Object> body = Map.of(
			"model", model,
			"messages", messages,
			"temperature", 0.7,
			"top_p", 0.9,
			"seed", 42
		);

		String response = webClient.post()
				.uri("https://router.huggingface.co/v1/chat/completions")
				.header("Authorization", "Bearer " + apiToken)
				.bodyValue(body)
				.retrieve()
				.bodyToMono(String.class)
				.block();

		return extractText(response);
	}

	private String extractText(String json) {
		try {
			JsonNode root = objectMapper.readTree(json);
			String content = root.get("choices").get(0).get("message").get("content").asText();

			return content.trim();
		} catch (Exception e) {
			throw new RuntimeException("Failed to parse Hugging Face response", e);
		}
	}
}
