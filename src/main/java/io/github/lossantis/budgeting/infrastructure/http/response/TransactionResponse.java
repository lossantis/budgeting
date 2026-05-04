package io.github.lossantis.budgeting.infrastructure.http.response;

import io.github.lossantis.budgeting.application.output.TransactionOutput;

public record TransactionResponse(String id, String category, String description, double amount) {
	public static TransactionResponse from(TransactionOutput transaction) {
		return new TransactionResponse(transaction.id(), transaction.category(), transaction.description(),
				transaction.value());
	}
}
