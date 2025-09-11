package com.trainibit.labs.spring_boot_mysql.repositories;

import com.trainibit.labs.spring_boot_mysql.models.AtmModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Nos permite hacer consultas a la base de datos
@Repository
public interface IAtmRepository extends JpaRepository<AtmModel, Long> {
}
