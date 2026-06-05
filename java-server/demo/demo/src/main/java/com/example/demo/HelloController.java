package com.example.demo;

import java.net.InetAddress;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() throws Exception {

        String hostname =
                InetAddress.getLocalHost().getHostName();

        return "<h1>SPRINGBOOT - ServerName: "
                + hostname +
                "</h1>";
    }
}