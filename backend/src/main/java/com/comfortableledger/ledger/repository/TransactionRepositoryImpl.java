package com.comfortableledger.ledger.repository;

import com.comfortableledger.ledger.domain.TransactionRecord;
import com.comfortableledger.ledger.domain.TransactionType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Tuple;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;
import org.springframework.data.jpa.domain.Specification;

public class TransactionRepositoryImpl implements TransactionRepositoryCustom {
    private final EntityManager entityManager;

    public TransactionRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public Map<TransactionType, BigDecimal> sumAmounts(Specification<TransactionRecord> specification) {
        CriteriaBuilder builder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tuple> query = builder.createTupleQuery();
        Root<TransactionRecord> root = query.from(TransactionRecord.class);
        query.multiselect(root.get("type"), builder.sum(root.<BigDecimal>get("amount")))
                .groupBy(root.get("type"));
        query.where(specification.toPredicate(root, query, builder));

        Map<TransactionType, BigDecimal> totals = new EnumMap<>(TransactionType.class);
        for (Tuple row : entityManager.createQuery(query).getResultList()) {
            totals.put(row.get(0, TransactionType.class), row.get(1, BigDecimal.class));
        }
        return totals;
    }
}
