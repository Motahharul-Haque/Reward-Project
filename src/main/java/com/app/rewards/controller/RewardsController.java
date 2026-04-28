package com.app.rewards.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.app.rewards.dto.CustomerRewardSummary;
import com.app.rewards.dto.RewardResponse;
import com.app.rewards.model.Transaction;
import com.app.rewards.repository.TransactionRepository;
import com.app.rewards.service.RewardsService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/rewards")
@Tag(name = "Rewards Calculator", description = "APIs for calculating customer reward points")
public class RewardsController {

    private final RewardsService rewardsService;
    private final TransactionRepository transactionRepository;

    public RewardsController(RewardsService rewardsService,
                              TransactionRepository transactionRepository) {
        this.rewardsService = rewardsService;
        this.transactionRepository = transactionRepository;
    }

    
    // GET /api/v1/rewards
    // Returns reward summaries for ALL customers
    
    @GetMapping
    @Operation(
        summary = "Get reward points for all customers",
        description = "Calculates and returns monthly and total reward points for every customer"
    )
    public ResponseEntity<RewardResponse> getAllCustomerRewards() {
        List<Transaction> transactions = transactionRepository.findAll();
        List<CustomerRewardSummary> summaries = rewardsService.calculateRewards(transactions);
        return ResponseEntity.ok(RewardResponse.success(summaries));
    }

    
    // GET /api/v1/rewards/{customerId}
    // Returns reward summary for ONE customer
    
    @GetMapping("/{customerId}")
    @Operation(
        summary = "Get reward points for a specific customer",
        description = "Calculates and returns monthly and total reward points for the given customer ID"
    )
    public ResponseEntity<?> getCustomerRewards(
            @Parameter(description = "Customer ID (e.g. C001)", example = "C001")
            @PathVariable String customerId) {

        List<Transaction> transactions = transactionRepository.findAll().stream()
                .filter(t -> t.getCustomerId().equalsIgnoreCase(customerId))
                .collect(Collectors.toList());

        if (transactions.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(RewardResponse.error("No transactions found for customer: " + customerId));
        }

        List<CustomerRewardSummary> summaries = rewardsService.calculateRewards(transactions);
        return ResponseEntity.ok(RewardResponse.success(summaries));
    }

    
    // GET /api/v1/rewards/calculate?amount={amount}
    // Quick single-amount points preview
    
    @GetMapping("/calculate")
    @Operation(
        summary = "Calculate points for a single purchase amount",
        description = "Returns the reward points that would be earned for a given transaction amount"
    )
    public ResponseEntity<?> calculatePointsForAmount(
            @Parameter(description = "Purchase amount in dollars", example = "120.00")
            @RequestParam double amount) {

        if (amount < 0) {
            return ResponseEntity.badRequest()
                    .body(RewardResponse.error("Amount cannot be negative"));
        }

        long points = rewardsService.calculatePoints(amount);
        return ResponseEntity.ok(java.util.Map.of(
                "amount", amount,
                "pointsEarned", points,
                "calculation", buildCalculationExplanation(amount, points)
        ));
    }

    
    // POST /api/v1/rewards/transactions
    // Add a new transaction to the in-memory store
    
    @PostMapping("/transactions")
    @Operation(
        summary = "Add a new transaction",
        description = "Adds a new purchase transaction to the in-memory data store"
    )
    public ResponseEntity<?> addTransaction(@Valid @RequestBody Transaction transaction) {
        transactionRepository.addTransaction(transaction);
        long points = rewardsService.calculatePoints(transaction.getAmount());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(java.util.Map.of(
                        "message", "Transaction added successfully",
                        "transactionId", transaction.getTransactionId(),
                        "pointsEarned", points
                ));
    }

    
    // GET /api/v1/rewards/transactions
    // View raw transactions (useful for debugging / demo)
    
    @GetMapping("/transactions")
    @Operation(
        summary = "Get all transactions",
        description = "Returns the raw list of all recorded transactions"
    )
    public ResponseEntity<?> getAllTransactions() {
        return ResponseEntity.ok(transactionRepository.findAll());
    }

    
    // Helper
    
    private String buildCalculationExplanation(double amount, long points) {
        if (amount <= 50) {
            return String.format("$%.2f ≤ $50 → 0 points", amount);
        } else if (amount <= 100) {
            return String.format("1 × $%.0f (amount between $50–$100) = %d points",
                    amount - 50, points);
        } else {
            long upperPoints = (long) ((amount - 100) * 2);
            long lowerPoints = 50L;
            return String.format("2 × $%.0f (above $100) + 1 × $50 (between $50–$100) = %d + %d = %d points",
                    amount - 100, upperPoints, lowerPoints, points);
        }
    }
}
