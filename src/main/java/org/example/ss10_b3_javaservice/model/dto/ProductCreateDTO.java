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
public class ProductCreateDTO {
    @NotBlank(message = "name can not blank")
    private String name;

    @NotNull(message = "quantity can not null")
    @Min(value = 0, message = "quantity must be greater than or equal to 0")
    private Long quantity;

    @NotBlank(message = "sku can not blank")
    private String sku;
}
