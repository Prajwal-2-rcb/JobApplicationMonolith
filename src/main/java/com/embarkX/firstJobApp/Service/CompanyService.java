package com.embarkX.firstJobApp.Service;

import com.embarkX.firstJobApp.Entity.Company;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface CompanyService {
    List<Company> getAllCompanies();

    Company updateCompany(Company company, Long id);

    void addCompany(Company company);
  

    Company getCompanyById(Long id);

    void deleteCompanyById(Long id);
}
