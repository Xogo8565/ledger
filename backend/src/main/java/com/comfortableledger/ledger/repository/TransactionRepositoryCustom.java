package com.comfortableledger.ledger.repository;

import com.comfortableledger.ledger.domain.TransactionRecord;
import com.comfortableledger.ledger.domain.TransactionType;
import java.math.BigDecimal;
import java.util.Map;
import org.springframework.data.jpa.domain.Specification;

public interface TransactionRepositoryCustom {
    Map<TransactionType, BigDecimal> sumAmounts(Specification<TransactionRecord> specification);
}
