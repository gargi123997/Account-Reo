package com.micro.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data@AllArgsConstructor
@Schema(
        name = "Error Response",
        description = "Schema should held error response details"
)
public class ErrorResponseDto {

    @Schema(
            description = "Api Path invoked by client"
    )
    private String apiPath;

    @Schema(
            description = "Error code representing error happened"
    )

    private HttpStatus errorCode;
    @Schema(
            description = "error massage representing the error info"
    )
 
    private String errorMessage;
    @Schema(
            description = "error time representing the error time"
    )
    private LocalDateTime errorTime;

}
