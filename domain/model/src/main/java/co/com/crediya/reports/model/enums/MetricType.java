package co.com.crediya.reports.model.enums;

public enum MetricType {
    APPROVED("approved"),
    REJECTED("rejected"),
    PENDING("pending");

    private final String value;

    MetricType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}