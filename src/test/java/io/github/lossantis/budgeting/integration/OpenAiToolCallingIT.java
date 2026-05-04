package io.github.lossantis.budgeting.integration;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.model.tool.ToolCallingChatOptions;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@EnabledIfSystemProperty(named = "OPENAI_API_KEY", matches = ".+")
class OpenAiToolCallingIT {

	@Autowired
	OpenAiChatModel chatModel;

	@Test
	void shouldCallToolUsingChatClient() {
		AtomicBoolean toolCalled = new AtomicBoolean(false);

		class TestTools {
			@Tool(description = "Returns pong")
			String ping() {
				toolCalled.set(true);
				return "pong";
			}
		}

		String response = ChatClient.create(chatModel).prompt("Call the ping tool and return only its result.")
				.tools(new TestTools()).options(OpenAiChatOptions.builder().build()).call().content();

		assertThat(toolCalled.get()).isTrue();
		assertThat(response).containsIgnoringCase("pong");
	}

	@Test
	void shouldCallToolUsingChatModelDirectly() {
		AtomicBoolean toolCalled = new AtomicBoolean(false);

		class TestTools {
			@Tool(description = "Returns pong")
			String ping() {
				toolCalled.set(true);
				return "pong";
			}
		}

		var toolCallbacks = MethodToolCallbackProvider.builder().toolObjects(new TestTools()).build()
				.getToolCallbacks();

		var options = ToolCallingChatOptions.builder().toolCallbacks(toolCallbacks).build();

		var response = chatModel.call(new Prompt("Call the ping tool and return only its result.", options));

		String content = Objects.requireNonNull(response.getResult()).getOutput().getText();

		assertThat(toolCalled.get()).isTrue();
		assertThat(content).containsIgnoringCase("pong");
	}
}
