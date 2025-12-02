package com.example.testingcapstone2.Controller;

import com.example.testingcapstone2.ApiResponse.ApiResponse;
import com.example.testingcapstone2.Model.Tester;
import com.example.testingcapstone2.Service.TesterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/test")
@RequiredArgsConstructor
public class TesterController {
    private final TesterService testerService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllTesters() {
        List<Tester> testers = testerService.getAllTesters();
        return ResponseEntity.status(200).body(testers);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTester(@Valid @RequestBody Tester tester) {


        testerService.addTester(tester);
        return ResponseEntity.status(200).body(new ApiResponse("Tester added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTester(@PathVariable Integer id, @Valid @RequestBody Tester tester) {
        testerService.updateTester(id, tester);


        return ResponseEntity.status(200).body(new ApiResponse("Tester updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTester(@PathVariable Integer id) {
         testerService.deleteTester(id);

        return ResponseEntity.status(200).body(new ApiResponse("Tester deleted successfully"));
    }

    //Endpoints
    @GetMapping("/age-range/{min}/{max}")
    public ResponseEntity<?> getTestersByAgeRange(@PathVariable Integer min, @PathVariable Integer max) {

        List<Tester> testers = testerService.getTestersByAgeRange(min, max);

        if (testers.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No testers found between ages " + min + " and " + max));
        }

        return ResponseEntity.status(200).body(testers);
    }

    @GetMapping("/country/{country}")
    public ResponseEntity<?> getTestersByCountry(@PathVariable String country) {
        List<Tester> testers = testerService.getTestersByCountry(country);

        if (testers.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No testers found in country: " + country));
        }

        return ResponseEntity.status(200).body(testers);
    }

}
