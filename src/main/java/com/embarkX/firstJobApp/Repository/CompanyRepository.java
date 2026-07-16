package com.embarkX.firstJobApp.Repository;

import com.embarkX.firstJobApp.Entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}
