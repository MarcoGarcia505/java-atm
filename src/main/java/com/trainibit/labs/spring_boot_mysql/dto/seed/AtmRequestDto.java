package com.trainibit.labs.spring_boot_mysql.dto.seed;

import java.util.List;

public class AtmRequestDto {
    private String number;
    private List<CashRequestDto> cashes;

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public List<CashRequestDto> getCashes() {
        return cashes;
    }

    public void setCashes(List<CashRequestDto> cashes) {
        this.cashes = cashes;
    }
}
