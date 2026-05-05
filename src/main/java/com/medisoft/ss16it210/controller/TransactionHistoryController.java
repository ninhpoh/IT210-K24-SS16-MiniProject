package com.medisoft.ss16it210.controller;

import com.medisoft.ss16it210.service.TransactionHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/transaction_history")
public class TransactionHistoryController {
    @Autowired
    private TransactionHistoryService transactionHistoryService;

    @GetMapping
    public String transactionHistory(Model model) {
        model.addAttribute("transactions", transactionHistoryService.getAll());
        return "transaction_history";
    }
}
