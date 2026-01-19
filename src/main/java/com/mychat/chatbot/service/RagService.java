package com.mychat.chatbot.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.mychat.chatbot.entity.KnowledgeEntity;
import com.mychat.chatbot.repository.KnowledgeRepository;

@Service
public class RagService {

	private final KnowledgeRepository knowledgeRepo;
	
	public RagService(KnowledgeRepository knowledgeRepo) {
		this.knowledgeRepo = knowledgeRepo;
	}
	
	public String retrieveContext(List<String> userInputs) {
		List<KnowledgeEntity> results = new ArrayList<>();
		for (String token : userInputs) {
			List<KnowledgeEntity> currResults = knowledgeRepo.search(token);
			for (KnowledgeEntity currResult : currResults) {
				results.add(currResult);
			}
		}
	
		return results.stream()
				.limit(3)
				.map(KnowledgeEntity::getContent)
				.collect(Collectors.joining("\n\n"));
	}

	public void upload(String content) {
		KnowledgeEntity entity = new KnowledgeEntity();
		entity.setContent(content);
		knowledgeRepo.save(entity);
	}
}
