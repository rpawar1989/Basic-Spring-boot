package com.example.microquest.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.microquest.domain.Quest;
import com.example.microquest.service.QuestService;

@RestController
@RequestMapping("/api/v1/quests")
public class QuestController {

	private final QuestService questService;

	public QuestController(QuestService questService) {
		this.questService = questService;
	}

	@GetMapping
	public List<Quest> findAll(@RequestParam(required = false) String category) {
		return questService.findAll(category);
	}
}
