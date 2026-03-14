package com.litethinking.orders.api.dto;

import java.time.Instant;
import java.util.List;

public record OrderResponseV2(
    String id,
    String customerEmail,
    List<String> items,
    double total,
    String status,
    String priority,  // NUEVO
    Instant createdAt,
    Instant updatedAt  // NUEVO
) {}
