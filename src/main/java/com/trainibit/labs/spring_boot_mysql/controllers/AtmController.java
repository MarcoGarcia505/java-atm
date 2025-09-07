package com.trainibit.labs.spring_boot_mysql.controllers;


import com.trainibit.labs.spring_boot_mysql.models.AtmModel;
import com.trainibit.labs.spring_boot_mysql.services.AtmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/atm")
public class AtmController {

    @Autowired
    private AtmService atmService;

    @GetMapping
    public ResponseEntity<Object> getBalance() {
        return ResponseEntity.ok(atmService.getBalance());
    }

    @PutMapping("/{amount}")
    public ResponseEntity<Object> withdrawMoney(@PathVariable double amount) {
        try {
            return ResponseEntity.ok(atmService.withdrawMoney(amount));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<Void> rechargeAtm(@RequestBody List<AtmModel> atmModel) {
        atmService.rechargeAtm(atmModel);
        return ResponseEntity.status(204).build();
    }

    @PostMapping("/seed")
    public ResponseEntity<List<AtmModel>> initialDataAtm(@RequestBody List<AtmModel> atmModel) {
        return ResponseEntity.ok(atmService.initialDataAtm(atmModel));
    }
}
