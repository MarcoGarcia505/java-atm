package com.trainibit.labs.spring_boot_mysql.repositories;

import com.trainibit.labs.spring_boot_mysql.models.AtmModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;


// Nos permite hacer consultas a la base de datos
@Repository
public interface IAtmRepository extends JpaRepository<AtmModel, Long> {
    Optional<AtmModel> findByDenomination(double denomination);
}
