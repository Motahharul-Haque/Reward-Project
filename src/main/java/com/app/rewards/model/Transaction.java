package com.app.rewards.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Represents a single customer purchase transaction.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    private String transactionId;

    @NotBlank(message = "Customer ID must not be blank")
    private String customerId;

    @NotBlank(message = "Customer name must not be blank")
    private String customerName;

    @NotNull(message = "Amount must not be null")
    @Positive(message = "Amount must be positive")
    private Double amount;

    @NotNull(message = "Transaction date must not be null")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate transactionDate;
}
