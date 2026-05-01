package io.github.lossantis.budgeting;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "OPENAI_API_KEY", matches = ".+")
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
