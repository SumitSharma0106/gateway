package com.example.gateway.dto;

import lombok.Data;

@Data
public class PickupOrderRequest {
    private String trackingNumber;
    private String customerName;
    private String addressLine1;
    private String city;
    private String state;
    private String zip;
    private String pickupDate;

}
