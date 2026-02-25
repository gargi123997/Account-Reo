package com.micro.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Schema(
        name = "Customer",
        description = "This schema to held customer and accounts information"
)
@Getter@Setter
public class CustomerDto {

    @NotEmpty(message = "name can not be a null or empty..")
    @Size(min = 2, max = 30 , message = "Length of customer name should be between 2 and 10")
    @Schema(
            description = "Customer Name ", example = "Amit roy"
    )
    private String name;

    @NotEmpty(message = "Email can not be a null or empty..")
    @Email(message = "Email address should be a valid value..")
    @Schema(
            description = "Customer Email", example = "Amit@gmail.com"
    )
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "mobile number must be 10 digit.. ")
    @Schema(
            description = "Customer Mobile Number", example = "1234567890"
    )
    private String mobileNumber;

    @Schema(
            description = "Account Details of customer"
    )
    private AccountsDto accountsDto;

}
