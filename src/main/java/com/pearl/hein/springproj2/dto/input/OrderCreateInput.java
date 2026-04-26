package com.pearl.hein.springproj2.dto.input;

import com.pearl.hein.springproj2.models.enums.OrderStatus;

import java.time.LocalDate;

public record OrderCreateInput(Long customerId, Double amount, LocalDate orderDate, OrderStatus orderStatus) {
}
