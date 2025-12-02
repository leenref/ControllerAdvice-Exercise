package com.example.testingcapstone2.Repository;

import com.example.testingcapstone2.Model.Tester;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TesterRepository extends JpaRepository<Tester,Integer> {
    Tester findTesterByTesterId(Integer testerId);

    //for endpoints
    @Query("select t from Tester t where t.age between :min and :max")
    List<Tester> findTestersByAgeRange(Integer min, Integer max);

    @Query("select t from Tester t where lower(t.country) = lower(:country)")
    List<Tester> findTestersByCountry(String country);


}
