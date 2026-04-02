package com.skillexchange.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.skillexchange.model.Connection;
import com.skillexchange.repository.ConnectionRepository;

@RestController
@CrossOrigin("*")
@RequestMapping("/connection")
public class ConnectionController {

    @Autowired
    private ConnectionRepository repo;

    // ✅ SEND REQUEST
    @PostMapping("/send")
    public Connection sendRequest(@RequestBody Connection c) {
        return repo.save(c);
    }
}