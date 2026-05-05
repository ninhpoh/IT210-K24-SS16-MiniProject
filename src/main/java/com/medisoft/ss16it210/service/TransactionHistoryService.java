package com.medisoft.ss16it210.service;

import com.medisoft.ss16it210.model.entity.TransactionHistory;
import com.medisoft.ss16it210.repository.TransactionHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionHistoryService {
    @Autowired
    private TransactionHistoryRepository transactionHistoryRepository;

    public List<TransactionHistory> getAll() {
        return transactionHistoryRepository.findAll();
    }
}
