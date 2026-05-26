package org.example.bai02_ss10.dto;

import lombok.Data;

@Data
public class OrderRequest {

    private Long userId;

    private Double totalAmount;
}
