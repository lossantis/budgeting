package io.github.lossantis.budgeting.infrastructure.http;

import io.github.lossantis.budgeting.application.ListTransactionsByCategoryUseCase;
import io.github.lossantis.budgeting.application.PersistTransactionUseCase;
import io.github.lossantis.budgeting.domain.Category;
import io.github.lossantis.budgeting.infrastructure.http.request.TransactionRequest;
import io.github.lossantis.budgeting.infrastructure.http.response.TransactionResponse;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
	private final PersistTransactionUseCase persistTransactionUseCase;
	private final ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase;

	public TransactionController(PersistTransactionUseCase persistTransactionUseCase,
			ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase) {
		this.persistTransactionUseCase = persistTransactionUseCase;
		this.listTransactionsByCategoryUseCase = listTransactionsByCategoryUseCase;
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
}
