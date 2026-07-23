package com.embarkX.firstJobApp.Exceptions;

public class CompanyNotFoundException extends RuntimeException {
    public CompanyNotFoundException(Long companyId) {
        super("Company not found with id : " + companyId);
    }
}
