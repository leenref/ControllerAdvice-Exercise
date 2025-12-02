package com.example.testingcapstone2.Service;

import com.example.testingcapstone2.ApiResponse.ApiException;
import com.example.testingcapstone2.Model.Company;
import com.example.testingcapstone2.Repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository companyRepository;

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    public void addCompany(Company company) {
        companyRepository.save(company);
    }

    public void updateCompany(Integer id, Company company) {
        Company old = companyRepository.findCompanyByCompanyId(id);
        if (old == null) {
            throw new ApiException("Company not found");
        }

        old.setName(company.getName());
        old.setUsername(company.getUsername());
        old.setPassword(company.getPassword());
        old.setEmail(company.getEmail());
        old.setWebsite(company.getWebsite());
        old.setDescription(company.getDescription());
        old.setIndustry(company.getIndustry());

        companyRepository.save(old);
    }

    public void deleteCompany(Integer id) {
        Company company = companyRepository.findCompanyByCompanyId(id);
        if (company == null) {
            throw new ApiException("Company not found");
        }

        companyRepository.delete(company);
    }

    // Endpoints
    public List<Company> getCompaniesByIndustry(String industry) {
        List<Company> companies = companyRepository.findCompaniesByIndustry(industry);

        if (companies.isEmpty()) {
            throw new ApiException("No companies found in industry: " + industry);
        }

        return companies;
    }
}
