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
import org.springframework.web.servlet.ModelAndView;

@Controller
public class CalculatorController {
    @RequestMapping("/")
    public String homePage(){
        System.out.println("pooki");
        return "homepage";
    }

    @RequestMapping("/result")
    public ModelAndView output(@RequestParam("no1")int blah1, @RequestParam("no2") int blah2, ModelAndView mv){
        int result = blah1 + blah2;
        mv.addObject("result", result); // setting object here
        mv.setViewName("result"); // setting view here
        return mv; // returning the view
    }

    @RequestMapping("/alienResult")
    public ModelAndView addAlien(@RequestParam("aId") int aId, @RequestParam("aName") String aName, ModelAndView mv){
        Alien alien = new Alien();
        alien.setaId(aId);
        alien.setaName(aName);
        mv.addObject(alien);
        mv.setViewName("alienResult");
        return mv;
    }
}
