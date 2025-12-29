package com.example.gateway.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PickupGetOrderResponse {

    private String id;
    private String trackingNumber;
    private String customerName;
    private String addressLine1;
    private String city;
    private String state;
    private String zip;
    private LocalDate pickupDate;

    private String confirmationNumber;
    private String status;

}
