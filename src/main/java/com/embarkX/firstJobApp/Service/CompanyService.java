package com.embarkX.firstJobApp.Service;

import com.embarkX.firstJobApp.Entity.Company;

import java.util.List;

public interface CompanyService {
    List<Company> getAllCompanies();

    Company updateCompany(Company company, Long id);
}
