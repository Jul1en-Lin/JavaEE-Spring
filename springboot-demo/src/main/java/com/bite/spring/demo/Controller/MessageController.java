package com.bite.spring.demo.Controller;

import lombok.Data;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Msg")
@Data
public class MessageController {
    private String from;
    private String to;
    private String msg;
    
    @RequestMapping("/send")
    public void send() {

    }

}
