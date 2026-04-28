package com.app.rewards.repository;

import org.springframework.stereotype.Repository;

import com.app.rewards.model.Transaction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * In-memory repository providing a sample three-month transaction dataset.
 */
@Repository
public class TransactionRepository {

    private final List<Transaction> transactions;

    public TransactionRepository() {
        this.transactions = initSampleData();
    }

    public List<Transaction> findAll() {
        return new ArrayList<>(transactions);
    }

    public void addTransaction(Transaction transaction) {
        if (transaction.getTransactionId() == null || transaction.getTransactionId().isBlank()) {
            transaction.setTransactionId("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        transactions.add(transaction);
    }

    // -----------------------------------------------------------------------
    // Sample dataset
    // -----------------------------------------------------------------------
    private List<Transaction> initSampleData() {
        List<Transaction> data = new ArrayList<>();

        // ── Customer 1: Alice Johnson (C001) ───────────────────────────────
        // Oct: $120 → 90 pts | $45 → 0 pts | $80 → 30 pts   → 120 pts
        // Nov: $150 → 140 pts | $200 → 250 pts               → 390 pts
        // Dec: $95 → 45 pts  | $110 → 70 pts | $60 → 10 pts  → 125 pts
        data.add(txn("TXN-001", "C001", "Alice Johnson",  120.00, LocalDate.of(2024, 10,  5)));
        data.add(txn("TXN-002", "C001", "Alice Johnson",   45.00, LocalDate.of(2024, 10, 12)));
        data.add(txn("TXN-003", "C001", "Alice Johnson",   80.00, LocalDate.of(2024, 10, 22)));
        data.add(txn("TXN-004", "C001", "Alice Johnson",  150.00, LocalDate.of(2024, 11,  3)));
        data.add(txn("TXN-005", "C001", "Alice Johnson",  200.00, LocalDate.of(2024, 11, 18)));
        data.add(txn("TXN-006", "C001", "Alice Johnson",   95.00, LocalDate.of(2024, 12,  7)));
        data.add(txn("TXN-007", "C001", "Alice Johnson",  110.00, LocalDate.of(2024, 12, 15)));
        data.add(txn("TXN-008", "C001", "Alice Johnson",   60.00, LocalDate.of(2024, 12, 28)));

        // ── Customer 2: Bob Smith (C002) ───────────────────────────────────
        // Oct: $30 → 0 pts  | $75 → 25 pts                   → 25 pts
        // Nov: $130 → 110 pts | $55 → 5 pts | $90 → 40 pts   → 155 pts
        // Dec: $175 → 200 pts | $100 → 50 pts                 → 250 pts
        data.add(txn("TXN-009", "C002", "Bob Smith",       30.00, LocalDate.of(2024, 10,  8)));
        data.add(txn("TXN-010", "C002", "Bob Smith",       75.00, LocalDate.of(2024, 10, 20)));
        data.add(txn("TXN-011", "C002", "Bob Smith",      130.00, LocalDate.of(2024, 11,  1)));
        data.add(txn("TXN-012", "C002", "Bob Smith",       55.00, LocalDate.of(2024, 11, 14)));
        data.add(txn("TXN-013", "C002", "Bob Smith",       90.00, LocalDate.of(2024, 11, 25)));
        data.add(txn("TXN-014", "C002", "Bob Smith",      175.00, LocalDate.of(2024, 12,  9)));
        data.add(txn("TXN-015", "C002", "Bob Smith",      100.00, LocalDate.of(2024, 12, 19)));

        // ── Customer 3: Carol Davis (C003) ─────────────────────────────────
        // Oct: $250 → 350 pts | $180 → 210 pts                → 560 pts
        // Nov: $300 → 450 pts                                  → 450 pts
        // Dec: $50 → 0 pts   | $99 → 49 pts | $145 → 140 pts  → 189 pts
        data.add(txn("TXN-016", "C003", "Carol Davis",    250.00, LocalDate.of(2024, 10,  2)));
        data.add(txn("TXN-017", "C003", "Carol Davis",    180.00, LocalDate.of(2024, 10, 16)));
        data.add(txn("TXN-018", "C003", "Carol Davis",    300.00, LocalDate.of(2024, 11,  6)));
        data.add(txn("TXN-019", "C003", "Carol Davis",     50.00, LocalDate.of(2024, 12,  4)));
        data.add(txn("TXN-020", "C003", "Carol Davis",     99.00, LocalDate.of(2024, 12, 11)));
        data.add(txn("TXN-021", "C003", "Carol Davis",    145.00, LocalDate.of(2024, 12, 23)));

        // ── Customer 4: David Wilson (C004) ────────────────────────────────
        // Oct: $20 → 0 pts                                     → 0 pts
        // Nov: $65 → 15 pts  | $105 → 60 pts                   → 75 pts
        // Dec: $220 → 290 pts | $88 → 38 pts | $115 → 80 pts   → 408 pts
        data.add(txn("TXN-022", "C004", "David Wilson",    20.00, LocalDate.of(2024, 10, 10)));
        data.add(txn("TXN-023", "C004", "David Wilson",    65.00, LocalDate.of(2024, 11,  7)));
        data.add(txn("TXN-024", "C004", "David Wilson",   105.00, LocalDate.of(2024, 11, 22)));
        data.add(txn("TXN-025", "C004", "David Wilson",   220.00, LocalDate.of(2024, 12,  3)));
        data.add(txn("TXN-026", "C004", "David Wilson",    88.00, LocalDate.of(2024, 12, 14)));
        data.add(txn("TXN-027", "C004", "David Wilson",   115.00, LocalDate.of(2024, 12, 27)));

        // ── Customer 5: Eva Martinez (C005) ────────────────────────────────
        // Oct: $500 → 900 pts | $350 → 650 pts                 → 1550 pts
        // Nov: $49.99 → 0 pts | $100.50 → 51 pts               → 51 pts
        // Dec: $72 → 22 pts   | $133.75 → 117 pts              → 139 pts
        data.add(txn("TXN-028", "C005", "Eva Martinez",   500.00, LocalDate.of(2024, 10,  1)));
        data.add(txn("TXN-029", "C005", "Eva Martinez",   350.00, LocalDate.of(2024, 10, 17)));
        data.add(txn("TXN-030", "C005", "Eva Martinez",    49.99, LocalDate.of(2024, 11,  9)));
        data.add(txn("TXN-031", "C005", "Eva Martinez",   100.50, LocalDate.of(2024, 11, 20)));
        data.add(txn("TXN-032", "C005", "Eva Martinez",    72.00, LocalDate.of(2024, 12,  6)));
        data.add(txn("TXN-033", "C005", "Eva Martinez",   133.75, LocalDate.of(2024, 12, 21)));

        return data;
    }

    private Transaction txn(String id, String custId, String name, double amount, LocalDate date) {
        return Transaction.builder()
                .transactionId(id)
                .customerId(custId)
                .customerName(name)
                .amount(amount)
                .transactionDate(date)
                .build();
    }
}
