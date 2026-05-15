package com.canteenwallet.service;

import com.canteenwallet.entity.Wallet;
import com.canteenwallet.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class WalletService {
    private final WalletRepository walletRepository;
    private final MessageSource messageSource;

    @Transactional
    public void transferMoney(
            Long formWallet,
            Long toWalletId,
            BigDecimal amount
    ){
//lấy ví A
        Wallet walletA = walletRepository
                .findById(formWallet)
                .orElseThrow();
        //Lấy ví B
        Wallet walletB = walletRepository
                .findById(toWalletId)
                .orElseThrow();
        // trừ tiền ví A
        walletA.setBalance(walletA.getBalance().subtract(amount));
        // lưu ví A
        walletRepository.save(walletA);

        // giả lập lỗi
        if(true){
            throw new RuntimeException("Lỗi hệ thống");
        }
        // Lưu ví B
        walletRepository.save(walletB);
    }
    // lưu systemlog
    @Transactional(
            propagation = Propagation.REQUIRES_NEW
    )
    public void saveSystemLog(String message) {

        // Logic lưu log vào database/file
        System.out.println("LOG: " + message);
    }
}
