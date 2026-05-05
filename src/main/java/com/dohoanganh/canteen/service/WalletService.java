package com.dohoanganh.canteen.service;

import com.dohoanganh.canteen.repository.WalletRepository;
import com.dohoanganh.canteen.entity.Wallet;
import com.dohoanganh.canteen.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {

        com.dohoanganh.canteen.entity.Wallet from = walletRepository.findById(fromWalletId).orElseThrow();
        com.dohoanganh.canteen.entity.Wallet to = walletRepository.findById(toWalletId).orElseThrow();


        from.setBalance(from.getBalance().subtract(amount));

        if (true) {
            throw new RuntimeException("Loi giua qua trinh");
        }
        to.setBalance(to.getBalance().add(amount));

        walletRepository.save(from);
        walletRepository.save(to);
    }

    @Transactional(Transactional.TxType.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("LOG: " + message);
    }
}