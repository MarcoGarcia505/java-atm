package com.trainibit.labs.spring_boot_mysql.models;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

@Entity
@Table(name="cash")
public class CashModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column
    private String type;

    @Column
    private int quantity;

    @Column
    private double denomination;

    @Column
    private double total;

    @ManyToOne
    @JoinColumn(name = "atm_id")
    private AtmModel atm;


    public AtmModel getAtm() {
        return atm;
    }

    public void setAtm(AtmModel atm) {
        this.atm = atm;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getDenomination() {
        return denomination;
    }

    public void setDenomination(double denomination) {
        this.denomination = denomination;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
