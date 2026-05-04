package io.github.lossantis.budgeting.integration;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.ai.openai.api.ResponseFormat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@EnabledIfSystemProperty(named = "OPENAI_API_KEY", matches = ".+")
public class OpenAiChatModelIT {
	@Autowired
	OpenAiApi openAiApi;

	@Test
	void shouldReceiveResponseWhenChatModelIsCalled() {
		var options = OpenAiChatOptions.builder().model("gpt-4o-mini").temperature(0.8)
				.responseFormat(ResponseFormat.builder().type(ResponseFormat.Type.TEXT).build()).build();

		var chatModel = OpenAiChatModel.builder().openAiApi(openAiApi).defaultOptions(options).build();

		var response = chatModel.call("create a budget register, with description, amount and place");

		assertThat(response).isNotEmpty();
	}
}
