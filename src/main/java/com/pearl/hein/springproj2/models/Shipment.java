package com.pearl.hein.springproj2.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "shipments")
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String address;
    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;
    @Column(name = "shipment_date")
    private LocalDate shipmentDate;
}
