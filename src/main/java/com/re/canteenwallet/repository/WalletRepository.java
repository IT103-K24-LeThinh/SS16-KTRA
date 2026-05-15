package com.re.canteenwallet.repository;

import com.re.canteenwallet.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Wallet getWalletByWalletId(Long walletId);
}
