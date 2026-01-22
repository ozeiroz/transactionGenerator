package com.aml.transactiongenerator;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Getter
@Setter
public class Transaction {
    private String externalTransactionId;
    private String userId;
    private String currency;
    private String merchantId;
    private String country;
    private BigDecimal amount;
    private Instant timestamp;

    public Transaction(String externalTransactionId, String userId, BigDecimal amount, String currency, String merchantId, String country, Instant timestamp) {
        this.externalTransactionId = externalTransactionId;
        this.userId = userId;
        this.amount = amount;
        this.currency = currency;
        this.merchantId = merchantId;
        this.country = country;
        this.timestamp = timestamp;
    }

    public static Transaction random() {
        ThreadLocalRandom random = ThreadLocalRandom.current();

        return new Transaction(UUID.randomUUID().toString(),
                "user-" + random.nextInt(1, 1000),
                BigDecimal.valueOf(random.nextDouble(1.0, 5000.0)).setScale(2, RoundingMode.HALF_UP),
                "USD",
                "merchant-" + random.nextInt(1, 100),
                "US",
                Instant.now());
    }
}