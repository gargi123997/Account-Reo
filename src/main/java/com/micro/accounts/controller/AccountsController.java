package com.micro.accounts.controller;

import com.micro.accounts.constance.AccountConstance;
import com.micro.accounts.dto.CustomerDto;
import com.micro.accounts.dto.ErrorResponseDto;
import com.micro.accounts.dto.ResponseDto;
import com.micro.accounts.service.IAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "CURD REST API for Accounts in FUN BANK",
        description = "CRUD REST APIs In FUN BANK To CREATE UPDATE FETCH AND DELETE Account details"
)
@RestController
@RequestMapping(path = "/accounts", produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
@Validated
public class AccountsController {

    @Autowired
    private IAccountService iAccountService;

    @Operation(
            summary = "Create Account REST API",
            description = "REST APIs to create new customer & Account inside FUN BANK"
    )
   @ApiResponses(
           {
                   @ApiResponse(
                           responseCode = "201",
                           description = "HTTP STATUS OK. Account Created Successfully..In FUN BANK"
                   ),
                   @ApiResponse(
                           responseCode = "500",
                           description = "HTTP STATUS Internal sever error",
                           content = @Content(
                                   schema = @Schema(
                                           implementation = ErrorResponseDto.class
                                   )
                           )
                   )
           }
   )
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto)
    {
        iAccountService.createAccount(customerDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto(AccountConstance.STATUS_201,AccountConstance.MESSAGE_201));
    }

    @Operation(
            summary = "Fetch Account Details  REST APIs",
            description = "REST APIs to Fetch Customer and Account Details Based on mobile number"
    )
    @ApiResponses(
            {
                    @ApiResponse(
                            responseCode = "200",
                            description = "HTTP STATUS OK"
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "HTTP STATUS Internal server error",
                            content = @Content(
                                    schema = @Schema(
                                            implementation = ErrorResponseDto.class
                                    )
                            )
                    )
            }
    )
    @GetMapping("/fetch")  
    public ResponseEntity<CustomerDto> fetchAccountDetails(@RequestParam
                                                               @Pattern (regexp = "^[0-9]{10}$", message = "Enter mobile number must be 10 digit") String mobileNumber){
       CustomerDto customerDto =  iAccountService.fetchAccount(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(customerDto);
    }

    @Operation(
            summary = "REST APIs to Update Account Details",
            description = "REST APIs to update account details based on a account number"
    )
   @ApiResponses(
           {
                   @ApiResponse(
                           responseCode = "200",
                           description = "HTTP STATUS OK"
                   ),
                   @ApiResponse(
                           responseCode = "500",
                           description = "HTTP STATUS INTERNAL SERVER ERROR",
                           content = @Content(
                                   schema = @Schema(
                                           implementation = ErrorResponseDto.class
                                   )
                           )
                   ),
                   @ApiResponse(
                           responseCode = "417",
                           description = "HTTP STATUS EXPECTATION_FAILED"
                   )
           }
   )
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateAccountDetails(@Valid @RequestBody CustomerDto customerDto)
    {
        boolean isUpdated =  iAccountService.updateAccount(customerDto);
        if (isUpdated)
        {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(AccountConstance.STATUS_200, AccountConstance.MESSAGE_200));
        }
        else {
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(AccountConstance.STATUS_417,AccountConstance.MESSAGE_417_UPDATE));
        }
    }

    @Operation(
            summary = "REST APIs for Delete Account",
            description = "REST APIs to delete account and customer details based on mobile number"
    )
    @ApiResponses(
            {
                    @ApiResponse(
                            responseCode = "200",
                            description = "HTTP STATUS OK"
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "HTTP STATUS INTERNAL SERVER ERROR"
                    ),
                    @ApiResponse(
                            responseCode = "417",
                            description = "HTTP STATUS EXPECTATION_FAILED"
            )
            }
    )
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteAccountDetails(@RequestParam
                                                                @Pattern (regexp = "^[0-9]{10}$", message = "Enter mobile number must be 10 digit")String mobileNumber){
        boolean isDeleted = iAccountService.deleteAccount(mobileNumber);
        if (isDeleted){
            return ResponseEntity.status(HttpStatus.OK)
                    .body( new ResponseDto(AccountConstance.STATUS_200, AccountConstance.MESSAGE_200));
        }
        else {
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(AccountConstance.STATUS_417, AccountConstance.MESSAGE_417_DELETE));
        }
    }
}
