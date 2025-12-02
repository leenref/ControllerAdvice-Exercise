package com.example.testingcapstone2.Controller;

import com.example.testingcapstone2.Service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/ai")
public class AiController {
    private final AiService aiService;

//    @GetMapping("/ask")
//    public ResponseEntity<?> askAI(@RequestParam String question){
//
//        String answer = aiService.askAI(question);
//
//        return ResponseEntity.status(200).body(answer);
//    }
}
