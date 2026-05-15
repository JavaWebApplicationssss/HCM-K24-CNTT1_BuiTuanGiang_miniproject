package com.canteenwallet.repository;

import com.canteenwallet.entity.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory,Long> {
    // query + paging
    Page<TransactionHistory> findByWalletId(
            Long walletId,
            Pageable pageable
    );
    // custom query HQL
    @Query("select t from TransactionHistory t where t.amount > :amount")
    List<TransactionHistory> findLargeTransactions(
            BigDecimal amount
    );
}
