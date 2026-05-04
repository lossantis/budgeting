package io.github.lossantis.budgeting.application;

import io.github.lossantis.budgeting.application.output.TransactionOutput;
import io.github.lossantis.budgeting.domain.Category;
import io.github.lossantis.budgeting.domain.TransactionRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ListTransactionsByCategoryUseCase {
	private final TransactionRepository transactionRepository;

	public ListTransactionsByCategoryUseCase(TransactionRepository transactionRepository) {
		this.transactionRepository = transactionRepository;
	}

	public List<TransactionOutput> execute(Category category) {
		return transactionRepository.findAllByCategory(category).stream().map(TransactionOutput::from).toList();
	}
}
