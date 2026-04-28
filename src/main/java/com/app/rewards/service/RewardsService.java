package com.app.rewards.service;


import org.springframework.stereotype.Service;

import com.app.rewards.dto.CustomerRewardSummary;
import com.app.rewards.dto.MonthlyReward;
import com.app.rewards.model.Transaction;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Core business logic for calculating customer reward points.
 * Only the integer dollar portion is used (floor of the amount).
 */
@Service
public class RewardsService {

    private static final double LOWER_THRESHOLD = 50.0;
    private static final double UPPER_THRESHOLD = 100.0;
    private static final int LOWER_BAND_POINTS = 1;
    private static final int UPPER_BAND_POINTS = 2;

    /**
     * Calculates the reward points for a single transaction amount.
     *
     * @param amount the purchase amount in dollars
     * @return points earned (never negative)
     */
    public long calculatePoints(double amount) {
        if (amount < LOWER_THRESHOLD) {
            return 0;
        }

        long points = 0;

        if (amount > UPPER_THRESHOLD) {
            // 2 points for every dollar above $100
            points += (long) ((amount - UPPER_THRESHOLD) * UPPER_BAND_POINTS);
            // 1 point for every dollar between $50 and $100 (full $50 band)
            points += (long) ((UPPER_THRESHOLD - LOWER_THRESHOLD) * LOWER_BAND_POINTS);
        } else {
            // 1 point for every dollar between $50 and the amount
            points += (long) ((amount - LOWER_THRESHOLD) * LOWER_BAND_POINTS);
        }

        return points;
    }

    /**
     * Calculates reward summaries for all customers from a list of transactions.
     *
     * @param transactions list of all transactions (may span multiple customers & months)
     * @return list of per-customer summaries sorted by customerId
     */
    public List<CustomerRewardSummary> calculateRewards(List<Transaction> transactions) {

        // Group transactions by customerId
        Map<String, List<Transaction>> byCustomer = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getCustomerId));

        return byCustomer.entrySet().stream()
                .map(entry -> buildCustomerSummary(entry.getKey(), entry.getValue()))
                .sorted(Comparator.comparing(CustomerRewardSummary::getCustomerId))
                .collect(Collectors.toList());
    }

    /**
     * Builds a {@link CustomerRewardSummary} for one customer.
     */
    private CustomerRewardSummary buildCustomerSummary(String customerId,
                                                        List<Transaction> transactions) {
        String customerName = transactions.get(0).getCustomerName();

        // Group by year+month
        Map<String, List<Transaction>> byYearMonth = transactions.stream()
                .collect(Collectors.groupingBy(t ->
                        t.getTransactionDate().getYear() + "-" +
                        t.getTransactionDate().getMonthValue()));

        List<MonthlyReward> monthlyRewards = byYearMonth.entrySet().stream()
                .map(e -> buildMonthlyReward(e.getValue()))
                .sorted(Comparator.comparingInt(MonthlyReward::getYear)
                        .thenComparingInt(MonthlyReward::getMonthNumber))
                .collect(Collectors.toList());

        long totalPoints = monthlyRewards.stream()
                .mapToLong(MonthlyReward::getPoints)
                .sum();

        double totalSpent = transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();

        return CustomerRewardSummary.builder()
                .customerId(customerId)
                .customerName(customerName)
                .monthlyRewards(monthlyRewards)
                .totalPoints(totalPoints)
                .totalTransactions(transactions.size())
                .totalAmountSpent(Math.round(totalSpent * 100.0) / 100.0)
                .build();
    }

    /**
     * Builds a {@link MonthlyReward} from all transactions in the same month.
     */
    private MonthlyReward buildMonthlyReward(List<Transaction> transactions) {
        // All transactions here share the same year-month
        int year = transactions.get(0).getTransactionDate().getYear();
        int monthNumber = transactions.get(0).getTransactionDate().getMonthValue();
        String monthName = transactions.get(0).getTransactionDate().getMonth().name();

        long points = transactions.stream()
                .mapToLong(t -> calculatePoints(t.getAmount()))
                .sum();

        double totalSpent = transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();

        return MonthlyReward.builder()
                .year(year)
                .month(monthName)
                .monthNumber(monthNumber)
                .points(points)
                .transactionCount(transactions.size())
                .totalSpent(Math.round(totalSpent * 100.0) / 100.0)
                .build();
    }
}
