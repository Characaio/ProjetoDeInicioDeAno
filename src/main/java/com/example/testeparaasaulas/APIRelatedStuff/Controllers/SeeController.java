package com.example.testeparaasaulas.APIRelatedStuff.Controllers;


import com.example.testeparaasaulas.APIRelatedStuff.Beans.SseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class SeeController {

    @Autowired
    private SseService sseService;

    @GetMapping("/stream")
    public SseEmitter stream() {
        return sseService.addEmitter();
    }
}
