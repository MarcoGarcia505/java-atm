package com.trainibit.labs.spring_boot_mysql.repositories;

import com.trainibit.labs.spring_boot_mysql.models.CashModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ICashRepository extends JpaRepository<CashModel, Long> {
    Optional<CashModel> findByDenomination(double denomination);
}
