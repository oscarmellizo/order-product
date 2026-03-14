package com.litethinking.orders.api.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

public record CreateOrderRequestV2(
    @NotBlank String customerEmail,
    @NotEmpty List<String> items,
    @Positive double total,
    @NotBlank String priority  // NUEVO campo en V2
) {}