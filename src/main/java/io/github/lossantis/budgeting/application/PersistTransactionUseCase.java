package io.github.lossantis.budgeting.application;

import io.github.lossantis.budgeting.application.input.PersistTransactionInput;
import io.github.lossantis.budgeting.application.output.TransactionOutput;
import io.github.lossantis.budgeting.domain.Transaction;
import io.github.lossantis.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class PersistTransactionUseCase {
	private final TransactionRepository transactionRepository;

	public PersistTransactionUseCase(TransactionRepository transactionRepository) {
		this.transactionRepository = transactionRepository;
	}

	@Tool(name = "persist-transaction", description = "Persist a new transaction")
	public TransactionOutput execute(PersistTransactionInput input) {
		var transaction = transactionRepository
				.save(new Transaction(input.description(), input.amount(), input.category()));

		return TransactionOutput.from(transaction);
	}
}
