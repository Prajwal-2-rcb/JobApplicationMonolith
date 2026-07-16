package com.embarkX.firstJobApp.Controller;


import com.embarkX.firstJobApp.Entity.Company;
import com.embarkX.firstJobApp.Service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/company")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @GetMapping("/getAllCompanies")
    public List<Company> getAllCompanies() {
          return  companyService.getAllCompanies();

    }
}
