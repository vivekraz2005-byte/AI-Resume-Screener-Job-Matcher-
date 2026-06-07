public class ResumeController {
    package com.ai.resume;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ResumeController {

    @Autowired
    private AIService aiService;

    @PostMapping("/analyze")
    public String analyze(@RequestBody ResumeRequest request) {
        return aiService.analyze(request.resume, request.jobDescription);
    }
}
    
}
