package io.github.lossantis.budgeting.infrastructure.http;

import io.github.lossantis.budgeting.application.ListTransactionsByCategoryUseCase;
import io.github.lossantis.budgeting.application.PersistTransactionUseCase;
import io.github.lossantis.budgeting.domain.Category;
import io.github.lossantis.budgeting.infrastructure.http.request.TransactionRequest;
import io.github.lossantis.budgeting.infrastructure.http.response.TransactionResponse;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import org.springframework.ai.audio.transcription.TranscriptionModel;
import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
	private final PersistTransactionUseCase persistTransactionUseCase;
	private final ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase;
	private final TranscriptionModel transcriptionModel;
	private final ChatClient chatClient;
	private static final String SYSTEM_PROMPT_PATH = "classpath:/prompts/system-message.st";
	private final TextToSpeechModel textToSpeechModel;

	public TransactionController(PersistTransactionUseCase persistTransactionUseCase,
			ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase, TranscriptionModel transcriptionModel,
			@Value(SYSTEM_PROMPT_PATH) Resource systemPrompt, ChatClient.Builder chatClientBuilder,
			TextToSpeechModel textToSpeechModel) throws IOException {
		this.persistTransactionUseCase = persistTransactionUseCase;
		this.listTransactionsByCategoryUseCase = listTransactionsByCategoryUseCase;
		this.transcriptionModel = transcriptionModel;
		this.chatClient = chatClientBuilder.defaultSystem(systemPrompt.getContentAsString(Charset.defaultCharset()))
				.defaultTools(persistTransactionUseCase, listTransactionsByCategoryUseCase).build();
		this.textToSpeechModel = textToSpeechModel;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public TransactionResponse createTransaction(@RequestBody TransactionRequest request) {
		var transaction = persistTransactionUseCase.execute(request.toInput());

		return TransactionResponse.from(transaction);
	}

	@GetMapping("/{category}")
	@ResponseStatus(HttpStatus.OK)
	public List<TransactionResponse> readTransactions(@PathVariable Category category) {
		return listTransactionsByCategoryUseCase.execute(category).stream().map(TransactionResponse::from).toList();
	}

	@PostMapping(value = "/ai", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = "audio/mp3")
	public ResponseEntity<Resource> transcribe(@RequestParam("file") MultipartFile file) {
		var resource = file.getResource();
		var userMessage = transcriptionModel.transcribe(resource);
		var result = chatClient.prompt().user(userMessage).call().content();

		assert result != null;
		byte[] audio = textToSpeechModel.call(result);

		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION,
						ContentDisposition.attachment().filename("audio.mp3").build().toString())
				.body(new ByteArrayResource(audio));
	}
}
