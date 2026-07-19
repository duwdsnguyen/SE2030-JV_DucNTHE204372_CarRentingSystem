package hsf.fucar.dto;

import hsf.fucar.enums.CarStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class CarDto {
    private Integer carId;

    @NotBlank
    @Size(max = 200)
    private String carName;

    @NotNull
    @Min(1900)
    private Integer carModelYear;

    @NotBlank
    @Size(max = 50)
    private String color;

    @NotNull
    @Min(1)
    private Integer capacity;

    @NotBlank
    @Size(max = 1000)
    private String description;

    @NotNull
    private LocalDate importDate;

    @NotNull
    private Integer producerId;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal rentPrice;

    @NotNull
    private CarStatus status = CarStatus.AVAILABLE;
}
