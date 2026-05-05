package com.medisoft.ss16it210.service;

import com.medisoft.ss16it210.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class WalletService {
    @Autowired
    private WalletRepository walletRepository;

    public void transferMoney(Long from, Long to, BigDecimal amount) {

    }
}
