package com.eazybytes.accounts.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountDto {

    @NotNull(message = "Account number cannot be null")
    @Min(value = 1000000000L, message = "Account number must be 10 digits")
    @Max(value = 9999999999L, message = "Account number must be 10 digits")
    private Long accountNumber;

    @NotBlank(message = "Account type is required")
    @Size(min = 3, max = 20, message = "Account type must be between 3 and 20 characters")
    private String accountType;

    @NotBlank(message = "Branch address is required")
    @Size(min = 5, max = 100, message = "Branch address must be between 5 and 100 characters")
    private String branchAddress;


}
