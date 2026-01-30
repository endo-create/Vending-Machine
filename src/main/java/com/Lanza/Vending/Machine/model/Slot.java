package com.Lanza.Vending.Machine.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "slots")
public class Slot {

    @Id
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String id;

    private String slotNumber;

    private int qtyProduct;

    private int maxCapacity;


    @ManyToOne
    @JoinColumn(name = "vending_machine_id", nullable = false)
    @JsonIgnore
    private VendingMachine vendingMachine;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
}
