package org.example.ss10_b3_javaservice.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InventoryRequestDTO {
    @NotBlank(message = "sku can not blank")
    private String sku;

    @NotNull(message = "quantity can not null")
    @Min(value = 1, message = "quantity must be greater than 0")
    private Long quantity;

    @NotNull(message = "keeper id can not null")
    private Long keeperId;
}
