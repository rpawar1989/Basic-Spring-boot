package com.example.microquest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MicroquestApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void listsStarterQuests() throws Exception {
		mockMvc.perform(get("/api/v1/quests"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].id").value("q-001"))
				.andExpect(jsonPath("$[0].title").value("Take the scenic route"))
				.andExpect(jsonPath("$.length()").value(3))
				.andExpect(jsonPath("$").isArray());
	}

	@Test
	void filtersQuestsByCategoryIgnoringCase() throws Exception {
		mockMvc.perform(get("/api/v1/quests").param("category", "OUTSIDE"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2))
				.andExpect(jsonPath("$[0].category").value("outside"))
				.andExpect(jsonPath("$[1].category").value("outside"));
	}

	@Test
	void returnsAnEmptyListForAnUnknownCategory() throws Exception {
		mockMvc.perform(get("/api/v1/quests").param("category", "unknown"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$").isArray())
				.andExpect(jsonPath("$.length()").value(0));
	}

	@Test
	void reportsServiceHealth() throws Exception {
		mockMvc.perform(get("/api/v1/health"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.status").value("UP"))
				.andExpect(jsonPath("$.service").value("microquest"));
	}

}
