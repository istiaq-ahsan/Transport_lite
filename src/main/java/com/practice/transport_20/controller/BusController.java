package com.practice.transport_20.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.practice.transport_20.service.BusService;

@RestController
@RequestMapping("/buses")

public class BusController {
    @Autowired
    private BusService busService;
    
}
