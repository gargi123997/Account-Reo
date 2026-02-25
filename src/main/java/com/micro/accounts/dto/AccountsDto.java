package com.micro.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jdk.jfr.Description;
import lombok.Data;

@Data
@Schema(
        name = "Account",
        description = "Schema to held account information"
)
public class AccountsDto {
// this is account number
    @NotEmpty(message = "Account number must be 10 digit...")

    @Pattern(regexp = "^[0-9]{10}$",message = "Account number must be 10 digit..")
    @Schema(
            description = "Account number of FUN BANK", example = "1234567890"
    )
    private Long accountNumber;

    @NotEmpty(message = "Account type can not be empty or null...")
    @Schema(
            description = "Account Type Of FUN BANK", example = "SAVING"
    )
    private String accountType;

    @NotEmpty(message = "Branch address can not be null or empty..")
    @Schema(
            description = "Branch Address Of FUN BANK",example = "ABC Road, Pune"
    )
    private String branchAddress;

}
