package com.trainibit.labs.spring_boot_mysql.services;

import com.trainibit.labs.spring_boot_mysql.models.AtmModel;
import com.trainibit.labs.spring_boot_mysql.repositories.IAtmRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AtmService {

    @Autowired
    private IAtmRepository atmRepository;

    public  Map<String, Object> getBalance() {
        Map<String, Object> dataServer = new HashMap<>();
        double total = 0;
        List<AtmModel> atm = atmRepository.findAll();

        for (AtmModel dataAtm: atm) {
            total += dataAtm.getTotal();
        }

        dataServer.put("total", total);
        dataServer.put("data", atmRepository.findAll());

        return dataServer;
    }

    @Transactional
    public Map<String, Object> withdrawMoney(double amount) {
        double originalAmount = amount;
        Map<Double, Integer> delivered = new HashMap<>();
        List<AtmModel> backupAtmModel = atmRepository.findAll();

        for (AtmModel data : atmRepository.findAll()) {
            int quantityUsed = 0;
            while (amount >= data.getDenomination() && data.getQuantity() > 0) {
                amount -= data.getDenomination();
                amount = Math.round(amount * 100.0) / 100.0;
                int quantity = data.getQuantity() - 1;
                data.setQuantity(quantity);
                data.setTotal(quantity * data.getDenomination());
                atmRepository.save(data);
                quantityUsed++;
            }
            if (quantityUsed > 0) {
                delivered.put(data.getDenomination(), quantityUsed);
            }
        }

        if (amount > 0) {
            throw new RuntimeException("We cat not withdraw the money because of the denomination are not compatible.");
        } else {
            Map<String, Object> details = new HashMap<>();
            details.put("withdraw", originalAmount);
            details.put("data", delivered);

            return details;
        }
    }

    public void rechargeAtm(List<AtmModel> atmModels) {
        for (AtmModel atmModel : atmModels) {
            atmRepository.findByDenomination(atmModel.getDenomination()).ifPresent(itemAtm -> {
                int completeQuantity = itemAtm.getQuantity() + atmModel.getQuantity();
                itemAtm.setQuantity(completeQuantity);
                itemAtm.setTotal(completeQuantity * itemAtm.getDenomination());
                atmRepository.save(itemAtm);
            });
        }
    }

    public List<AtmModel> initialDataAtm(List<AtmModel> atmModels) {
        return atmRepository.saveAll(atmModels);
    }
}
