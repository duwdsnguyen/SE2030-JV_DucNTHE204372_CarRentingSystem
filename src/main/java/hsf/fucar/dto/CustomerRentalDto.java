package hsf.fucar.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CustomerRentalDto {

    @NotNull(message = "Please select a car")
    private Integer carId;

    @NotNull
    @FutureOrPresent(message = "Pickup date must be today or in the future")
    private LocalDate pickupDate;

    @NotNull
    private LocalDate returnDate;

    @AssertTrue(message = "Return date must be after pickup date")
    public boolean isReturnDateAfterPickupDate() {
        return pickupDate == null || returnDate == null || returnDate.isAfter(pickupDate);
    }
}