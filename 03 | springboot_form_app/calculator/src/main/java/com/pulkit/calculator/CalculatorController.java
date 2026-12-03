// com/pulkit/calculator/CalculatorController.java
package com.pulkit.calculator;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.HttpRequestHandler;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CalculatorController {
    @RequestMapping("/")
    public String homePage(){
        System.out.println("pooki"); // for debugging purposes
        return "homepage.jsp";
    }

    @RequestMapping("/result")
    public String Output(HttpServletRequest req, HttpSession session){
        int no1 = Integer.parseInt(req.getParameter("no1"));
        int no2 = Integer.parseInt(req.getParameter("no2"));
        int result = no1 + no2;
        session.setAttribute("result", result);
        return "result.jsp";
    }
}
