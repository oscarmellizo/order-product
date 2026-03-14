package com.litethinking.orders.client;

import com.litethinking.orders.error.NotFoundException;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.stereotype.Component;

@Component
public class FeignErrorDecoder implements ErrorDecoder {
    
    @Override
    public Exception decode(String methodKey, Response response) {
        return switch (response.status()) {
            case 404 -> new NotFoundException("Product not found");
            case 503 -> new RuntimeException("Products service unavailable");
            default -> new RuntimeException("Error calling products service");
        };
    }
}

