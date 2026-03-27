package com.practice.springAiWorkshop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practice.springAiWorkshop.service.AudioService;
import com.practice.springAiWorkshop.service.ChatService;
import com.practice.springAiWorkshop.service.ImageService;

@RestController
public class AIController {

	@Autowired
	ChatService chatService;
	
	@Autowired
	ImageService imageService;
	
	@Autowired
	AudioService audioService;
	
	@GetMapping("/ask-ai")
	public String askAI(@RequestParam String prompt) {
		return chatService.askAI(prompt);
	}
	
	@GetMapping("/generate-image")
	public String generateImage(@RequestParam String prompt) {
		return imageService.generateImage(prompt);
	}
	
	@GetMapping("/generate-audio")
	public String generateAudio(@RequestParam String prompt) {
		return audioService.convertTextToSpeech(prompt);
	}
	
}
