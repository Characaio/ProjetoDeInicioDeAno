package com.example.testeparaasaulas.APIRelatedStuff.Controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller

public class BaseController {

    @GetMapping()
    public String oi() {
        return "redirect:/FrontEnd/Html/AuthPages/login.html";
    }
}
