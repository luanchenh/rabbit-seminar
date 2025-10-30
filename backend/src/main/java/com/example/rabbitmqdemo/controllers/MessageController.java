package com.example.rabbitmqdemo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.rabbitmqdemo.responses.RestResponse;
import com.example.rabbitmqdemo.services.MessageProducerService;

@RestController
@RequestMapping("/api/message")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {org.springframework.web.bind.annotation.RequestMethod.GET, 
    org.springframework.web.bind.annotation.RequestMethod.POST, 
    org.springframework.web.bind.annotation.RequestMethod.PUT, 
    org.springframework.web.bind.annotation.RequestMethod.DELETE, 
    org.springframework.web.bind.annotation.RequestMethod.OPTIONS})
public class MessageController {
    @Autowired
    private MessageProducerService messageProducerService;

    @PostMapping("/{message}")
    public ResponseEntity<RestResponse<String>> sendMessage(@PathVariable(name = "message") String message) {
        String response = this.messageProducerService.send(message);
        return ResponseEntity.ok().body(new RestResponse<>(
            200, true, response
        ));
    }
    
}