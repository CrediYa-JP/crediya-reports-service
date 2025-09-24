package co.com.crediya.reports.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportSummary {
    private Long totalApprovedLoans;
    private BigDecimal totalAmountLoaned;
    private String lastUpdated;
}