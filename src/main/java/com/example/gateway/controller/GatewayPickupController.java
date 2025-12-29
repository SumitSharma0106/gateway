package com.example.gateway.controller;

import com.example.gateway.dto.PickupGetOrderResponse;
import com.example.gateway.dto.PickupOrderRequest;
import com.example.gateway.dto.PickupOrderResponse;
import com.example.gateway.service.GatewayPickupService;
import io.micrometer.observation.annotation.Observed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pickup")
public class GatewayPickupController {
    private static final Logger log = LoggerFactory.getLogger(GatewayPickupController.class);

    private final GatewayPickupService gatewayPickupService;

    public GatewayPickupController(GatewayPickupService gatewayPickupService) {
        this.gatewayPickupService = gatewayPickupService;
    }

    @PostMapping
    @Observed(name = "gateway.pickup")
    public ResponseEntity<PickupOrderResponse> createPickup(@RequestBody PickupOrderRequest request) {
        log.info("Received pickup request at gateway");

        PickupOrderResponse response = gatewayPickupService.forwardPickup(request);

        log.info("Gateway returning confirmationNumber={}", response.getConfirmationNumber());


        return ResponseEntity.ok()
                .body(response);
    }

    @GetMapping("/{trackingNumber}")
    public ResponseEntity<PickupGetOrderResponse> getPickup(@PathVariable String trackingNumber) {
        log.info("Received GET request at gateway for trackingNumber={}", trackingNumber);

        PickupGetOrderResponse response = gatewayPickupService.getPickup(trackingNumber);

        log.info("Gateway returning GET response for trackingNumber={}", trackingNumber);

        return ResponseEntity.ok(response);
    }
}
