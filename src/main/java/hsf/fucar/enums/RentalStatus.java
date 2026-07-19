package hsf.fucar.enums;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Arrays;

public enum RentalStatus {
    PENDING("Pending"),
    ACTIVE("Active"),
    RETURNING("Returning"),
    COMPLETED("Completed"),
    REJECTED("Rejected");

    private final String dbValue;

    RentalStatus(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    public static RentalStatus fromDbValue(String dbValue) {
        return Arrays.stream(values())
                .filter(status -> status.dbValue.equalsIgnoreCase(dbValue) || status.name().equalsIgnoreCase(dbValue))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown rental status: " + dbValue));
    }

    @Override
    public String toString() {
        return dbValue;
    }

    @Converter(autoApply = true)
    public static class RentalStatusConverter implements AttributeConverter<RentalStatus, String> {
        @Override
        public String convertToDatabaseColumn(RentalStatus status) {
            return status == null ? null : status.getDbValue();
        }

        @Override
        public RentalStatus convertToEntityAttribute(String dbValue) {
            return dbValue == null ? null : RentalStatus.fromDbValue(dbValue);
        }
    }
}
