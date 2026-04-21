package com.example.oders.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor

public class OrderItemDTO {
    private String productName;
    private Integer quantity;
}
