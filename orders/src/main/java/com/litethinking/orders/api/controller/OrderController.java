package com.litethinking.orders.api.controller;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.litethinking.orders.api.dto.CreateOrderRequest;
import com.litethinking.orders.api.dto.OrderResponse;
import com.litethinking.orders.service.OrderService;

import io.swagger.v3.oas.annotations.Operation;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    @Deprecated
    @Operation(summary = "Crear órdenes V1 - DEPRECADO, usar V2", deprecated = true)
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse create(@Valid @RequestBody CreateOrderRequest req) {
        return service.create(req);
    }

    /*@PostMapping("/batch/without-transaction")
    @Operation(summary = "Crear múltiples órdenes SIN transacción (cada una se guarda independiente)")
    public Map<String, String> createBatchWithoutTransaction(@Valid @RequestBody List<CreateOrderRequest> requests) {
        try {
            service.createMultipleOrdersWithoutTransaction(requests);
            return Map.of("message", "Todas las órdenes creadas exitosamente");
        } catch (Exception e) {
            return Map.of("message", "Error: " + e.getMessage(),
                    "note", "Las órdenes anteriores al error SÍ se guardaron");
        }
    }

    @PostMapping("/batch/with-transaction")
    @Operation(summary = "Crear múltiples órdenes CON transacción (todo o nada)")
    public Map<String, String> createBatchWithTransaction(@Valid @RequestBody List<CreateOrderRequest> requests) {
        try {
            service.createMultipleOrdersWithTransaction(requests);
            return Map.of("message", "Todas las órdenes creadas exitosamente");
        } catch (Exception e) {
            return Map.of("message", "Error: " + e.getMessage(),
                    "note", "NINGUNA orden se guardó (rollback completo)");
        }
    }*/

    @GetMapping("/{id}")
    @Deprecated // Marca como deprecado
    @Operation(summary = "Obtener orden V1 - DEPRECADO, usar V2", deprecated = true)
    public ResponseEntity<OrderResponse> getById(@PathVariable Long id) {
        OrderResponse response = service.getById(id);
        return ResponseEntity.ok()
                .header("Deprecation", "true")
                .header("Sunset", "2026-06-30") // Fecha de eliminación
                .header("Link", "</api/v2/orders>; rel=\"successor-version\"")
                .body(response);
    }

    /*@GetMapping
    public List<OrderResponse> find(@RequestParam(required = false) String customerEmail) {
        if (customerEmail == null || customerEmail.isBlank())
            return List.of();
        return service.findByCustomerEmail(customerEmail);
    }*/

    /*@GetMapping("/search")
    @Operation(summary = "Buscar órdenes con filtros múltiples")
    public List<OrderResponse> searchWithFilters(
            @RequestParam(required = false) String customerEmail,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Double minTotal,
            @RequestParam(required = false) Double maxTotal) {
        return service.searchWithFilters(customerEmail, status, minTotal, maxTotal);
    }

    @GetMapping("/paginated")
    @Operation(summary = "Buscar órdenes con paginación")
    public Page<OrderResponse> findPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction) {
        return service.findPaginated(page, size, sortBy, direction);
    }*/

}
