package com.hackerrank.burger.beans;

import java.time.LocalDateTime;

public record ErrorResponse(LocalDateTime timestamp,
    int status,
    String message) {
}
