package com.re.canteenwallet.service;

import com.re.canteenwallet.entity.TransactionHistory;
import com.re.canteenwallet.repository.TransactionHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransactionHistoryService {
    private final TransactionHistoryRepository transactionHistoryRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = Exception.class)
    public void saveSystemLog(String message) {
        try {
            String logMessage = "[" + LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            ) + "] " + message;

            log.info("System Log: {}", logMessage);


            TransactionHistory history = new TransactionHistory();
            history.setAmount(0.0);
            history.setWallet(null);

            transactionHistoryRepository.save(history);

        } catch (Exception e) {

            log.error("Lỗi khi lưu system log: {}", e.getMessage());
            throw new RuntimeException("Không thể lưu log: " + e.getMessage());
        }
    }

}
