package io.github.lossantis.budgeting.integration;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@EnabledIfSystemProperty(named = "OPENAI_API_KEY", matches = ".+")
public class OpenAiChatClientIT {
	@Autowired
	OpenAiChatModel openAiChatModel;

	@Test
	void shouldExecuteSumWhenPrompted() {
		ChatClient chatClient = ChatClient.builder(openAiChatModel).defaultSystem("You are a calculator").build();

		var response = chatClient.prompt().user("2 + 2").call().content();

		assertThat(response).isNotNull();
		assertThat(response).contains("4");
	}
}
