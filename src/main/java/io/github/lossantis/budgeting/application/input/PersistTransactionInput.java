package io.github.lossantis.budgeting.application.input;

import io.github.lossantis.budgeting.domain.Category;
import org.springframework.ai.tool.annotation.ToolParam;

public record PersistTransactionInput(@ToolParam(description = "Transaction description") String description,
		@ToolParam(description = "Transaction amount") long amount,
		@ToolParam(description = "Transaction category") Category category) {
}
