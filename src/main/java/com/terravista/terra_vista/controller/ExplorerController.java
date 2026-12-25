package com.terravista.terra_vista.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ExplorerController {

    @GetMapping("/explorer")
    public String explorer() {
        return "explorer";
    }
}