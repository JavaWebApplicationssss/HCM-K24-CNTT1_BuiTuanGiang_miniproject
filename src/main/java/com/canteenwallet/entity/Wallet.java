package com.canteenwallet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Entity
    @Table
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class Wallet{
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private BigDecimal balance;
        // wallet có nhiều transactionhistory
    @OneToMany(
            mappedBy = "wallet",
            fetch=FetchType.LAZY,
            cascade = CascadeType.REMOVE
    )
    private List<TransactionHistory> transactionHistories;
    }

