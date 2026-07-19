package hsf.fucar.dto;

import hsf.fucar.enums.RentalStatus;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class CarRentalDto {
    private Integer carRenId;

    @NotNull
    private Integer customerId;

    @NotNull
    private Integer carId;

    @NotNull
    private LocalDate pickupDate;

    @NotNull
    private LocalDate returnDate;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal rentPrice;

    @NotNull
    private RentalStatus status = RentalStatus.ACTIVE;

    @AssertTrue(message = "Return date must be after pickup date")
    public boolean isReturnDateAfterPickupDate() {
        return pickupDate == null || returnDate == null || returnDate.isAfter(pickupDate);
    }
}
