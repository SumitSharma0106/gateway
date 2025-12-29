package com.example.gateway.service;

import com.example.gateway.dto.PickupGetOrderResponse;
import com.example.gateway.dto.PickupOrderRequest;
import com.example.gateway.dto.PickupOrderResponse;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GatewayPickupService {

    @Autowired
   RestTemplate restTemplate;

    private static final Logger log = LoggerFactory.getLogger(GatewayPickupService.class);

    private final Timer forwardTimer;

    public GatewayPickupService(MeterRegistry meterRegistry) {
        this.forwardTimer = Timer.builder("fedex.pickup.gateway.forward.time")
                .description("Time taken by gateway to forward pickup orders")
                .register(meterRegistry);
    }

    public PickupOrderResponse forwardPickup(PickupOrderRequest request) {
        return restTemplate.postForObject(
                "http://localhost:8081/internal/pickup",
                request,
                PickupOrderResponse.class
        );
        // ✔ Allowed in Spring MVC
    }

    public PickupGetOrderResponse getPickup(String trackingNumber) {
        String url = "http://localhost:8081/internal/pickup" + "/" + trackingNumber;
        return restTemplate.getForObject(url, PickupGetOrderResponse.class);
    }




}
