package com.app.rewards.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Holds reward points earned by a customer in a single calendar month.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MonthlyReward {

    private int year;
    private String month;       // e.g. "JANUARY", "FEBRUARY"
    private int monthNumber;    // 1-12
    private long points;
    private int transactionCount;
    private double totalSpent;
}
