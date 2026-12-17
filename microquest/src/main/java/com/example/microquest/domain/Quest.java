package com.example.microquest.domain;

public record Quest(
		String id,
		String title,
		String description,
		int estimatedMinutes,
		String category) {
}
