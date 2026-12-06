// com/pulkit/calculator/CalculatorController.java
package com.pulkit.calculator;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.HttpRequestHandler;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {
    @RequestMapping("/")
    public String homePage(){
        System.out.println("pooki");
        return "homepage";
    }

    @RequestMapping("/result")
    public String Output(@RequestParam("no1")int blah1, @RequestParam("no2") int blah2, Model obj){ // directly passing variable here
        int result = blah1 + blah2;
        obj.addAttribute("result", result);
        return "result";
    }
}
