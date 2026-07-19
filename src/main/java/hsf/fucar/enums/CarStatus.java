package hsf.fucar.enums;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Arrays;

public enum CarStatus {
    AVAILABLE("Available"),
    RENTED("Rented"),
    MAINTENANCE("Maintenance");

    private final String dbValue;

    CarStatus(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    public static CarStatus fromDbValue(String dbValue) {
        return Arrays.stream(values())
                .filter(status -> status.dbValue.equalsIgnoreCase(dbValue) || status.name().equalsIgnoreCase(dbValue))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown car status: " + dbValue));
    }

    @Override
    public String toString() {
        return dbValue;
    }

    @Converter(autoApply = true)
    public static class CarStatusConverter implements AttributeConverter<CarStatus, String> {
        @Override
        public String convertToDatabaseColumn(CarStatus status) {
            return status == null ? null : status.getDbValue();
        }

        @Override
        public CarStatus convertToEntityAttribute(String dbValue) {
            return dbValue == null ? null : CarStatus.fromDbValue(dbValue);
        }
    }
}
