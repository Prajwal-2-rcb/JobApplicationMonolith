package com.embarkX.firstJobApp.Service;


import com.embarkX.firstJobApp.Entity.Company;
import com.embarkX.firstJobApp.Exceptions.CompanyNotFoundException;
import com.embarkX.firstJobApp.Repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    @Override
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    @Override
    public Company updateCompany(Company company, Long id) {
        // Check if the company exists in the database
        Company existingCompany = companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found with id: " + id));
        existingCompany.setName(company.getName());
        existingCompany.setDescription(company.getDescription());
        return companyRepository.save(existingCompany);

    }

    @Override
    public void  addCompany(Company company) {
        companyRepository.save(company);
    }

    @Override
    public Company getCompanyById(Long id) {
        return companyRepository.findById(id).orElseThrow(() -> new CompanyNotFoundException(id));
    }

    @Override
    public void deleteCompanyById(Long id) {
        companyRepository.deleteById(id);
    }

}
