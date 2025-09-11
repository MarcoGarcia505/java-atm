package com.trainibit.labs.spring_boot_mysql.services;

import com.trainibit.labs.spring_boot_mysql.dto.BranchDto;
import com.trainibit.labs.spring_boot_mysql.dto.MoneyDto;
import com.trainibit.labs.spring_boot_mysql.dto.seed.BranchRequestDto;
import com.trainibit.labs.spring_boot_mysql.models.AtmModel;
import com.trainibit.labs.spring_boot_mysql.models.BranchModel;
import com.trainibit.labs.spring_boot_mysql.models.CashModel;
import com.trainibit.labs.spring_boot_mysql.repositories.IBranchRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class BranchService {

    @Autowired
    private IBranchRepository branchRepository;

    @Autowired
    private CashService atmService;

    public Map<String, Object> getBalanceAtmById(Long idBranch, Long idAtm) {
        BranchModel branch = branchRepository.findById(idBranch).orElseThrow();
        List<AtmModel> atms = branch.getAtm();

        AtmModel atm = atms.stream().filter(item -> item.getId() == idAtm).findFirst().orElseThrow();

        return atmService.getBalance(atm.getCash());
    }

    @Transactional
    public Map<String, Object> withdrawAtm(Long idBranch, Long idAtm, Double amount) {
        BranchModel branch = branchRepository.findById(idBranch).orElseThrow();
        List<AtmModel> atms = branch.getAtm();
        Map<String, Object> listCash = Map.of();

        if (atms.stream().count() == 0) {
            throw new RuntimeException("Without ATM'S IN");
        }

        for (AtmModel atm: atms) {
            if (atm.getId() == idAtm) {
                listCash = atmService.withdrawMoney(amount, atm);
            }
        }

        return listCash;
    }

    @Transactional
    public void rechargeAtms(Long idBranch, List<BranchDto> branches) {
        BranchModel branch = branchRepository.findById(idBranch).orElseThrow();
        List<AtmModel> atms = branch.getAtm();
        for (AtmModel atm: atms) {
            for (BranchDto branchRequest: branches) {
                if (branchRequest.getId_cajero() == atm.getId()) {
                    List<CashModel> moneyAtAtms = atm.getCash();
                    List<MoneyDto> moneyAtAtmsRequest = branchRequest.getEfectivo();
                    atmService.rechargeAtm(moneyAtAtms, moneyAtAtmsRequest);
                }
            }
        }
    }


    @Transactional
    public void seedRechargeBranch(List<BranchRequestDto> branches) {
            branches.forEach(branchRequest -> {
                BranchModel branch = new BranchModel();
                branch.setName(branchRequest.getName());

                List<AtmModel> atms = branchRequest.getAtms().stream().map(atmRequest -> {
                    AtmModel atm = new AtmModel();
                    atm.setNumber(atmRequest.getNumber());

                    List<CashModel> cashes = atmRequest.getCashes().stream().map(cashRequest -> {
                        CashModel cash = new CashModel();
                        cash.setType(cashRequest.getType());
                        cash.setQuantity(cashRequest.getQuantity());
                        cash.setDenomination(cashRequest.getDenomination());
                        cash.setTotal(cashRequest.getTotal());
                        cash.setAtm(atm);
                        return cash;
                    }).collect(Collectors.toList());

                    atm.setCash(cashes);
                    atm.setBrach(branch);
                    return atm;
                }).collect(Collectors.toList());

                branch.setAtm(atms);
                branchRepository.save(branch);
            });
    }
}
