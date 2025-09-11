package com.trainibit.labs.spring_boot_mysql.controllers;

import com.trainibit.labs.spring_boot_mysql.dto.BranchDto;
import com.trainibit.labs.spring_boot_mysql.dto.seed.BranchRequestDto;
import com.trainibit.labs.spring_boot_mysql.models.BranchModel;
import com.trainibit.labs.spring_boot_mysql.models.CashModel;
import com.trainibit.labs.spring_boot_mysql.services.BranchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/v1/sucursales")
public class BranchController {

    @Autowired
    private BranchService branchService;

    @GetMapping("/{idBranch}/cajeros/{idAtm}")
    public ResponseEntity<Object> getBalanceAtm(@PathVariable Long idBranch, @PathVariable Long idAtm) {
        try {
            return ResponseEntity.ok(branchService.getBalanceAtmById(idBranch, idAtm));
        } catch (NoSuchElementException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{idBranch}/cajeros")
    public ResponseEntity<String> rechargeAtms(@PathVariable Long idBranch, @RequestBody List<BranchDto> branches) {
        try {
            branchService.rechargeAtms(idBranch, branches);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/{idBranch}/cajeros/{idAtm}/montos/{amount}")
    public ResponseEntity<Object> withdrawAtm(@PathVariable Long idBranch, @PathVariable Long idAtm, @PathVariable Double amount ) {
        try {
            return ResponseEntity.ok(branchService.withdrawAtm(idBranch, idAtm, amount));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/seed")
    public ResponseEntity<Void> seedRechargeBranch(@RequestBody List<BranchRequestDto> branches) {
        branchService.seedRechargeBranch(branches);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
