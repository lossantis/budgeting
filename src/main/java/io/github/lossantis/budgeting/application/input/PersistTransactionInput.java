package io.github.lossantis.budgeting.application.input;

import io.github.lossantis.budgeting.domain.Category;

public record PersistTransactionInput(String description, long amount, Category category) {
}
