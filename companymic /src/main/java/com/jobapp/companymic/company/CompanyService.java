package com.jobapp.companymic.company;

import com.jobapp.companymic.company.dto.ReviewMessage;

import java.util.List;

public interface CompanyService {

    List<Company> getAllCompanies();

    boolean updateCompany(Company updatedcompany , Long id );

    void createCompany(Company company);

    boolean deleteCompanyById(Long id);

    Company getCompanyById(Long id);


    public void updateCompanyRating(ReviewMessage reviewMessage);



}
