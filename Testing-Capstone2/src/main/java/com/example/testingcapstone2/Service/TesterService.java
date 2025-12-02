package com.example.testingcapstone2.Service;

import com.example.testingcapstone2.ApiResponse.ApiException;
import com.example.testingcapstone2.Model.Tester;
import com.example.testingcapstone2.Repository.TesterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TesterService {
    private final TesterRepository testerRepository;

    public List<Tester> getAllTesters(){
        return testerRepository.findAll();
    }

    public void addTester(Tester tester){
        testerRepository.save(tester);
    }

    public void updateTester(Integer id, Tester tester) {
        Tester old = testerRepository.findTesterByTesterId(id);
        if (old == null){
            throw new ApiException("Tester not found");
        }

        old.setName(tester.getName());
        old.setUsername(tester.getUsername());
        old.setPassword(tester.getPassword());
        old.setEmail(tester.getEmail());
        old.setAge(tester.getAge());
        old.setCountry(tester.getCountry());
        old.setInterests(tester.getInterests());

        testerRepository.save(old);

    }

    public void deleteTester(Integer id){
        Tester tester=testerRepository.findTesterByTesterId(id);

        if(tester==null){
          throw new ApiException("tester not found");
        }
        testerRepository.delete(tester);
    }

    //End points
    public List<Tester> getTestersByAgeRange(Integer min, Integer max) {
        List<Tester> testers =testerRepository.findTestersByAgeRange(min, max);

        if (testers.isEmpty()) {
           throw new ApiException( "No testers found for this age range " );
        }
        return testers;
    }

    public List<Tester> getTestersByCountry(String country) {
        List<Tester> testers =testerRepository.findTestersByCountry(country);

        if (testers.isEmpty()) {
            throw new ApiException( "No testers found for this country " );
        }
        return testers;
    }
}
