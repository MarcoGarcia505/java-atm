package com.trainibit.labs.spring_boot_mysql.dto;

public class MoneyDto {
    private Double denominacion;
    private String tipo;
    private Integer cantidad;

    public MoneyDto (String tipo, Integer cantidad, Double denominacion) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.denominacion = denominacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getDenominacion() {
        return denominacion;
    }

    public void setDenominacion(Double denominacion) {
        this.denominacion = denominacion;
    }
}
