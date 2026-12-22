package com.example.microquest.service;

import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;

import com.example.microquest.domain.Quest;

@Service
public class QuestService {

	private final List<Quest> quests = List.of(
			new Quest("q-001", "Take the scenic route",
					"Walk a street nearby that you have never taken before.", 20, "outside"),
			new Quest("q-002", "Spot five colors",
					"Find five different colors on a short walk and take note of them.", 15, "outside"),
			new Quest("q-003", "Try a local favorite",
					"Visit a nearby cafe or shop you have not tried yet.", 30, "food"));

	public List<Quest> findAll(String category) {
		if (category == null || category.isBlank()) {
			return quests;
		}

		String normalizedCategory = category.trim().toLowerCase(Locale.ROOT);
		return quests.stream()
				.filter(quest -> quest.category().toLowerCase(Locale.ROOT).equals(normalizedCategory))
				.toList();
	}
}
