package io.github.lossantis.budgeting.infrastructure.persistence.repository;

import io.github.lossantis.budgeting.domain.Category;
import io.github.lossantis.budgeting.infrastructure.persistence.entity.TransactionEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.repository.CrudRepository;

public interface TransactionEntityRepository extends CrudRepository<TransactionEntity, UUID> {

	List<TransactionEntity> findAllByCategory(Category category);
}
