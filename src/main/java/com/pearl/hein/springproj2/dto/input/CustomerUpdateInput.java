package com.pearl.hein.springproj2.dto.input;

public record CustomerUpdateInput(Long id, String name, String phone, boolean status) {
}
