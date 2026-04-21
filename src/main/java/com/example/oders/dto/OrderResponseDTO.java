package com.example.oders.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Setter
@Getter
@AllArgsConstructor

public class OrderResponseDTO {
    Long id;
    String productName;
    Double price;
    List<OrderItemDTO> items;
}

