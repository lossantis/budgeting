package io.github.lossantis.budgeting.infrastructure.http.request;

import io.github.lossantis.budgeting.application.input.PersistTransactionInput;
import io.github.lossantis.budgeting.domain.Category;

public record TransactionRequest(String description, Category category, long amount) {
	public PersistTransactionInput toInput() {
		return new PersistTransactionInput(description, amount, category);
	}
}
