package com.example.holamundo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HolaMundoController {

    @GetMapping("/")
    @ResponseBody
    public String holaMundo() {
        return "<h1>Hola mundo</h1>";
    }
}