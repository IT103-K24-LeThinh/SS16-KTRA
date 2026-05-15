package com.re.canteenwallet.service;

import com.re.canteenwallet.entity.Wallet;
import com.re.canteenwallet.repository.TransactionHistoryRepository;
import com.re.canteenwallet.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WalletService {
    private final WalletRepository walletRepository;
    private final TransactionHistoryService transactionHistoryService;

    @Transactional(rollbackFor = Exception.class)
    public void transferMoney(Long fromWalletId, Long toWalletId, Double amount) {
        Wallet fromWallet = walletRepository.findById(fromWalletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví gửi"));
        Wallet toWallet = walletRepository.findById(toWalletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví nhận"));

        if (fromWallet.getBalance() < amount)
            throw new RuntimeException("Số dư không đủ");

        fromWallet.setBalance(fromWallet.getBalance() - amount);
        walletRepository.save(fromWallet);

        toWallet.setBalance(toWallet.getBalance() + amount);
        walletRepository.save(toWallet);

        try {
            transactionHistoryService.saveSystemLog(
                "Chuyển tiền thành công: Từ ví " + fromWalletId +
                " sang ví " + toWalletId + " số tiền: " + amount
            );
        } catch (Exception e) {
            transactionHistoryService.saveSystemLog(
                "Lỗi khi lưu log: " + e.getMessage()
            );
        }
    }

}
