package com.app.rewards.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Standard API response envelope for all reward endpoints.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RewardResponse {

    private String status;
    private String message;
    private LocalDateTime timestamp;
    private List<CustomerRewardSummary> data;
    private int totalCustomers;
    private long grandTotalPoints;

    public static RewardResponse success(List<CustomerRewardSummary> data) {
        long grandTotal = data.stream()
                .mapToLong(CustomerRewardSummary::getTotalPoints)
                .sum();
        return RewardResponse.builder()
                .status("SUCCESS")
                .message("Reward points calculated successfully")
                .timestamp(LocalDateTime.now())
                .data(data)
                .totalCustomers(data.size())
                .grandTotalPoints(grandTotal)
                .build();
    }

    public static RewardResponse error(String message) {
        return RewardResponse.builder()
                .status("ERROR")
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
