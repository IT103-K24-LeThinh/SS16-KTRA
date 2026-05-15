package com.re.canteenwallet.repository;

import com.re.canteenwallet.entity.TransactionHistory;
import com.re.canteenwallet.entity.Wallet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {
    Page<TransactionHistory> findByWallet(Wallet wallet, Pageable pageable);

    List<TransactionHistory> findByAmountGreaterThan(double amountIsGreaterThan);
}
