package com.example.testingcapstone2.Repository;

import com.example.testingcapstone2.Model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CompanyRepository extends JpaRepository<Company,Integer> {
    Company findCompanyByCompanyId(Integer categoryId);

    //For endpoints
    @Query("select c from Company c where lower(c.industry) = lower(:industry)")
    List<Company> findCompaniesByIndustry(String industry);

    @Query("select comp.companyId from Company comp where lower(comp.name) = lower(:name)")
    Integer findCompanyIdByName(String name);


}
