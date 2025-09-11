package com.trainibit.labs.spring_boot_mysql.dto.seed;

import java.util.List;

public class BranchRequestDto {
    private String name;
    private List<AtmRequestDto> atms;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<AtmRequestDto> getAtms() {
        return atms;
    }

    public void setAtms(List<AtmRequestDto> atms) {
        this.atms = atms;
    }
}
