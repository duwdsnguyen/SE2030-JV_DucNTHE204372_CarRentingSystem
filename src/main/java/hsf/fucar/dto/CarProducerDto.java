package hsf.fucar.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CarProducerDto {
    private Integer producerId;

    @NotBlank
    @Size(max = 100)
    private String producerName;

    @NotBlank
    @Size(max = 200)
    private String address;

    @NotBlank
    @Size(max = 100)
    private String country;
}
