package com.trainibit.labs.spring_boot_mysql.models;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

import java.util.List;

@Entity
@Table(name = "atm")
public class AtmModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String number;

    @ManyToOne
    @JoinColumn(name = "brach_id")
    private BranchModel brach;

    @OneToMany(mappedBy = "atm", cascade = CascadeType.ALL)
    private List<CashModel> cash;

    public BranchModel getBrach() {
        return brach;
    }

    public void setBrach(BranchModel brach) {
        this.brach = brach;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public List<CashModel> getCash() {
        return cash;
    }

    public void setCash(List<CashModel> cash) {
        this.cash = cash;
    }
}
