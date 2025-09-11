package com.trainibit.labs.spring_boot_mysql.models;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

import java.util.List;

@Entity
@Table(name = "brach")
public class BranchModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    // This is the way to make ONE TO MANY to table ATM
    @OneToMany(mappedBy = "brach", cascade = CascadeType.ALL)
    private List<AtmModel> atm;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<AtmModel> getAtm() {
        return atm;
    }

    public void setAtm(List<AtmModel> atm) {
        this.atm = atm;
    }
}
