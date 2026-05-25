package org.example.ss10_b3_javaservice.model.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WarehouseKeeperCreateDTO {
    @JsonAlias("name")
    @NotBlank(message = "full name can not blank")
    private String fullName;

    @JsonAlias({"code", "sku"})
    @NotBlank(message = "staff code can not blank")
    private String staffCode;
}
