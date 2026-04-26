package com.pearl.hein.springproj2.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "customer_id")
    private Long id;
    @Column(name = "customer_name")
    private String name;
    @Column(name = "customer_phone")
    private String phone;
    @Column(name = "customer_status")
    private boolean status;
    @OneToMany(fetch = FetchType.LAZY,mappedBy = "customer")
    private List<Order> orderList;
}
