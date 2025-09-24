package co.com.crediya.reports.model.loanmetric;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class LoanMetric {
    private String metricType;
    private String period;
    private Long count;
    private BigDecimal totalAmount;
    private LocalDateTime lastUpdated;
}