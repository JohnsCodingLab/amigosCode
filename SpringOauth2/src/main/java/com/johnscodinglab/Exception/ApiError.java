package com.johnscodinglab.Exception;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;
import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
public class ApiError {
    String path;
    String message;
    int statusCode;
    ZonedDateTime zonedDateTime;
    List<String> errors;
}
