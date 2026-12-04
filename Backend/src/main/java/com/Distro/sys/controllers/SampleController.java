package com.Distro.sys.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/sample")
public class SampleController {
    public SampleController() {
    }

    @GetMapping
    public String getMethodName() {
        return "Verified";
    }

}
