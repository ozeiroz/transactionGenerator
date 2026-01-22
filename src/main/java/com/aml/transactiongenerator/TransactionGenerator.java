package com.aml.transactiongenerator;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class TransactionGenerator {

    @PostMapping
    public Transaction generateTransaction() {
        System.out.println("Transaction generated");

        return Transaction.random();
    }
}