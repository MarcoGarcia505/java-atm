package com.trainibit.labs.spring_boot_mysql.repositories;

import com.trainibit.labs.spring_boot_mysql.models.BranchModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBranchRepository extends JpaRepository<BranchModel, Long> {
}
