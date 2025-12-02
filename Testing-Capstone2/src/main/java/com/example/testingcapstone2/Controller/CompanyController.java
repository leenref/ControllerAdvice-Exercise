package com.example.testingcapstone2.Controller;


import com.example.testingcapstone2.ApiResponse.ApiResponse;
import com.example.testingcapstone2.Model.Company;
import com.example.testingcapstone2.Service.CompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/company")
@RequiredArgsConstructor
public class CompanyController {
    private final CompanyService companyService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCompanies() {
        return ResponseEntity.status(200).body(companyService.getAllCompanies());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCompany(@Valid @RequestBody Company company) {
        companyService.addCompany(company);
        return ResponseEntity.status(200).body(new ApiResponse("Company added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCompany(@PathVariable Integer id, @Valid @RequestBody Company company) {
         companyService.updateCompany(id, company);


        return ResponseEntity.status(200).body(new ApiResponse("Company updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCompany(@PathVariable Integer id) {
        companyService.deleteCompany(id);

        return ResponseEntity.status(200).body(new ApiResponse("Company deleted successfully"));
    }

    //Endpoints
    @GetMapping("/industry/{industry}")
    public ResponseEntity<?> getCompaniesByIndustry(@PathVariable String industry) {
        List<Company> companies = companyService.getCompaniesByIndustry(industry);

        return ResponseEntity.status(200).body(companies);
    }

}
