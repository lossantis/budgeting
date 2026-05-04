package io.github.lossantis.budgeting.integration;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@EnabledIfSystemProperty(named = "OPENAI_API_KEY", matches = ".+")
public class OpenAiTranscriptionModelIT {
	@Autowired // see properties in application.properties
	OpenAiAudioTranscriptionModel openAiAudioTranscriptionModel;

	@ParameterizedTest
	@CsvSource({"recording_1.mp3, 50 euros", "recording_2.mp3, 2 euros", "recording_3.mp3, 5 euros",
			"recording_4.mp3, 1 euro", "recording_5.mp3, 10 euros",})
	public void shouldContainExpectedKeywordsWhenAudioFileAreProcessed(String filename, String expectedKeywords) {
		var recording = new ClassPathResource("/audio/" + filename);

		var response = openAiAudioTranscriptionModel.call(recording);

		assertThat(response).isNotEmpty();
		assertThat(response).containsIgnoringCase(expectedKeywords);
	}
}
