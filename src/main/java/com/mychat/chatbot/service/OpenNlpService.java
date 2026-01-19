package com.mychat.chatbot.service;

import java.io.InputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import opennlp.tools.sentdetect.*;
import opennlp.tools.tokenize.*;

@Service
public class OpenNlpService {

	private SentenceDetectorME sentenceDetector;
	private TokenizerME tokenizer;
	
	@PostConstruct
	public void init() throws Exception {
		// sentence model
		try (InputStream in = new ClassPathResource("opennlp/en-sent.bin").getInputStream()) {
			sentenceDetector = new SentenceDetectorME(new SentenceModel(in));
		}
		// token model
		try (InputStream in = new ClassPathResource("opennlp/en-token.bin").getInputStream()) {
			tokenizer = new TokenizerME(new TokenizerModel(in));
		}
	}

	public List<String> findKeyTokens(String userInput) {
		List<String> sentences = sentences(userInput);
		Set<String> result = new HashSet<>();
		for (String sentence : sentences) {
			List<String> tokens 
			= tokens(sentence).stream()
				.map(String::toLowerCase)
				.filter(t -> t.matches("[a-z]+"))   // keep words only
				.filter(t -> !STOP.contains(t))
				.collect(Collectors.groupingBy(w -> w, Collectors.counting()))
				.entrySet().stream()
				.sorted(Map.Entry.<String,Long>comparingByValue().reversed())
				.limit(5)                       // top-5 most frequent
				.map(Map.Entry::getKey)
				.toList();
			for (String token : tokens) {
				result.add(token);
			}
		}
		return result.stream().toList();
	}

	public List<String> sentences(String paragraph) {
		return Arrays.asList(sentenceDetector.sentDetect(paragraph));
	}

	public List<String> tokens(String sentence) {
		return Arrays.asList(tokenizer.tokenize(sentence));
	}

	private final Set<String> STOP = Set.of("a","an","the","is","are","in","on","and");

	public List<String> keyTokens(String text) {
		return tokens(text).stream()
			.map(String::toLowerCase)
			.filter(t -> t.matches("[a-z]+"))   // keep words only
			.filter(t -> !STOP.contains(t))
			.collect(Collectors.groupingBy(w -> w, Collectors.counting()))
			.entrySet().stream()
			.sorted(Map.Entry.<String,Long>comparingByValue().reversed())
			.limit(5)                       // top-5 most frequent
			.map(Map.Entry::getKey)
			.toList();
	}
}
