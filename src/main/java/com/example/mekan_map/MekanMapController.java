package com.example.mekan_map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MekanMapController {
   @RequestMapping("/")
    public String index() {
        return "index.html";
    }

}
