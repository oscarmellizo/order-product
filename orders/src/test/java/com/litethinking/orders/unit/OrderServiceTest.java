package com.litethinking.orders.unit;

import org.junit.jupiter.api.Test;
import java.util.List;

import com.litethinking.orders.api.dto.CreateOrderRequest;
import com.litethinking.orders.repository.OrderRepository;
import com.litethinking.orders.repository.entity.OrderEntity;
import com.litethinking.orders.service.OrderService;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

class OrderServiceTest {

    /*@Test
    void create_shouldSaveOrder() {
        OrderRepository repo = mock(OrderRepository.class);
        OrderService service = new OrderService(repo);

        var req = new CreateOrderRequest("test@example.com", List.of("i1","i2"), 10.0);

        var resp = service.create(req);

        assertThat(resp.customerEmail()).isEqualTo("test@example.com");
        assertThat(resp.items()).hasSize(2);
        assertThat(resp.status()).isEqualTo("CREATED");
        verify(repo, times(1)).save(any(OrderEntity.class));
    }*/
}

