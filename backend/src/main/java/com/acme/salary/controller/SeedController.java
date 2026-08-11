package com.acme.salary.controller;

import com.acme.salary.service.SeedService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/seed")
public class SeedController {
    private final SeedService s;

    public SeedController(SeedService s) {
        this.s = s;
    }

    @PostMapping("/employees")
    Map<String, Object> seed(@RequestParam(defaultValue = "10000") int count) {
        return Map.of("requested", count, "created", s.seed(count));
    }
}
