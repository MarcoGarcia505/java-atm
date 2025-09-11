package com.trainibit.labs.spring_boot_mysql.dto;

import java.util.List;

public class BranchDto {
    private Long id_cajero;
    private List<MoneyDto> efectivo;

    public Long getId_cajero() {
        return id_cajero;
    }

    public void setId_cajero(Long id_cajero) {
        this.id_cajero = id_cajero;
    }

    public List<MoneyDto> getEfectivo() {
        return efectivo;
    }

    public void setEfectivo(List<MoneyDto> efectivo) {
        this.efectivo = efectivo;
    }
}
