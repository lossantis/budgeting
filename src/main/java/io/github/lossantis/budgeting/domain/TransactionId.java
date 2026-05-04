package io.github.lossantis.budgeting.domain;

import java.util.UUID;

public record TransactionId(UUID uuid) {
	public TransactionId() {
		this(UUID.randomUUID());
	}
}
