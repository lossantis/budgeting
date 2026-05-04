package io.github.lossantis.budgeting.integration;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.ai.openai.OpenAiAudioSpeechModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest()
@ActiveProfiles("test")
@EnabledIfSystemProperty(named = "OPENAI_API_KEY", matches = ".+")
public class OpenAiSpeechModelIT {
	@Autowired
	OpenAiAudioSpeechModel openAiSpeechModel;

	@Test
	public void shouldProduceTextWhenAudioIsProvided() throws IOException {
		var response = openAiSpeechModel.call("The service amount cost is 80 euros. Can I confirm the payment?");

		assertThat(response).isNotNull();
		assertThat(response).hasSizeGreaterThan(1024);

		var tempFile = Files.createTempFile("openai_audio_", ".mp3");
		Files.write(tempFile, response);

		System.out.println(tempFile.toAbsolutePath());
	}
}
