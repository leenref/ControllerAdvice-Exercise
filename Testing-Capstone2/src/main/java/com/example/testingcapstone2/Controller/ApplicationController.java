package com.example.testingcapstone2.Controller;

import com.example.testingcapstone2.ApiResponse.ApiResponse;
import com.example.testingcapstone2.Model.Application;
import com.example.testingcapstone2.Service.ApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/application")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @GetMapping("/get")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.status(200).body(applicationService.getAll());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@Valid @RequestBody Application application) {
        applicationService.add(application);
        return ResponseEntity.status(200).body(new ApiResponse("Application submitted"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        applicationService.delete(id);
        return ResponseEntity.status(200).body(new ApiResponse("Application deleted"));
    }

    @PutMapping("/approve/{id}")
    public ResponseEntity<?> approveApplication(@PathVariable Integer id) {

        applicationService.approveApplication(id);
        return ResponseEntity.status(200).body(new ApiResponse("Application approved"));
    }

    @PutMapping("/reject/{id}")
    public ResponseEntity<?> rejectApplication(@PathVariable Integer id) {

        applicationService.rejectApplication(id);
        return ResponseEntity.status(200).body(new ApiResponse("Application rejected"));
    }
}
