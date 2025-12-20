package com.batariloa.DFT_Audio_Recognition.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DummyController {

    @GetMapping("/api/v1/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("hello");
    }
}
