package com.trainibit.labs.spring_boot_mysql.services;

import com.trainibit.labs.spring_boot_mysql.dto.MoneyDto;
import com.trainibit.labs.spring_boot_mysql.models.AtmModel;
import com.trainibit.labs.spring_boot_mysql.models.CashModel;
import com.trainibit.labs.spring_boot_mysql.repositories.IAtmRepository;
import com.trainibit.labs.spring_boot_mysql.repositories.ICashRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CashService {

    @Autowired
    private ICashRepository cashRepository;

    public  Map<String, Object> getBalance(List<CashModel> cashes) {
        Map<String, Object> dataServer = new HashMap<>();
        List<MoneyDto> dataDenominations = new ArrayList<>();
        double total = 0;

        for (CashModel dataAtm: cashes) {
            total += dataAtm.getTotal();
            dataDenominations.add(new MoneyDto(dataAtm.getType(), dataAtm.getQuantity(), dataAtm.getDenomination()));
        }

        dataServer.put("total", total);
        dataServer.put("data", dataDenominations);

        return dataServer;
    }

    @Transactional
    public Map<String, Object> withdrawMoney(double amount, AtmModel atm) {
        double originalAmount = amount;
        Map<Double, Integer> delivered = new HashMap<>();

        for (CashModel data : atm.getCash()) {
            int quantityUsed = 0;
            while (amount >= data.getDenomination() && data.getQuantity() > 0) {
                amount -= data.getDenomination();
                amount = Math.round(amount * 100.0) / 100.0;
                int quantity = data.getQuantity() - 1;
                data.setQuantity(quantity);
                data.setTotal(quantity * data.getDenomination());
                cashRepository.save(data);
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

    public void rechargeAtm(List<CashModel> cashModels, List<MoneyDto> moneyAtAtmsRequest) {
        for (CashModel cashModel : cashModels) {
            for (MoneyDto moneyAtAtmRequest: moneyAtAtmsRequest) {
                if (cashModel.getDenomination() == moneyAtAtmRequest.getDenominacion()) {
                    int completeQuantity = cashModel.getQuantity() + moneyAtAtmRequest.getCantidad();
                    cashModel.setQuantity(completeQuantity);
                    cashModel.setTotal(completeQuantity * cashModel.getDenomination());
                    cashRepository.save(cashModel);
                }
            }
        }
    }
}
