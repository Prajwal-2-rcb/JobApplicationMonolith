package com.embarkX.firstJobApp.Controller;


import com.embarkX.firstJobApp.Entity.Company;
import com.embarkX.firstJobApp.Service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/company")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @GetMapping("/getAllCompanies")
    public ResponseEntity<List<Company>> getAllCompanies() {
          return  ResponseEntity.ok(companyService.getAllCompanies());

    }

    @PutMapping("/updateCompany/{id}")
    public ResponseEntity<Company> updateCompany(@RequestBody Company company,@PathVariable Long id) {
        // Call the service layer to update the company
        return ResponseEntity.ok(companyService.updateCompany(company, id));
    }

    @PostMapping("/addCompany")
    public ResponseEntity<String> addCompany(@RequestBody Company company) {
        // Call the service layer to add the company
        companyService.addCompany(company);
        return ResponseEntity.ok("Company added successfully");
    }

    @GetMapping("/getCompanyById/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable Long id) {
        // Call the service layer to retrieve the company by ID
        companyService.getCompanyById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/deleteCompany/{id}")
    public ResponseEntity<String> deleteCompany(@PathVariable Long id) {
        // Call the service layer to delete the company by ID
        companyService.deleteCompanyById(id);
        return ResponseEntity.ok("Company deleted successfully");
    }
}
