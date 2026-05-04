package io.github.lossantis.budgeting.infrastructure.persistence.repository;

import io.github.lossantis.budgeting.domain.Category;
import io.github.lossantis.budgeting.domain.Transaction;
import io.github.lossantis.budgeting.domain.TransactionRepository;
import io.github.lossantis.budgeting.infrastructure.persistence.entity.TransactionEntity;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class JpaTransactionRepository implements TransactionRepository {
	private final TransactionEntityRepository transactionEntityRepository;

	public JpaTransactionRepository(TransactionEntityRepository transactionEntityRepository) {
		this.transactionEntityRepository = transactionEntityRepository;
	}

	@Override
	public Transaction save(Transaction transaction) {
		var entity = TransactionEntity.from(transaction);
		return transactionEntityRepository.save(entity).toDomain();
	}

	@Override
	public List<Transaction> findAllByCategory(Category category) {
		return transactionEntityRepository.findAllByCategory(category).stream().map(TransactionEntity::toDomain)
				.toList();
	}
}
