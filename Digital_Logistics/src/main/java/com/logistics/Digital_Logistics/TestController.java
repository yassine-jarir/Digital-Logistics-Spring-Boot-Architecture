package com.logistics.Digital_Logistics;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class TestController {

    @GetMapping("/test")
    public String testEndpoint() {
        return "Digital Logistics API is working!";
    }
}
