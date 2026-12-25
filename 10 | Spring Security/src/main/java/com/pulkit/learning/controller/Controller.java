// com/pulkit/learning/controller/Controller.java
package com.pulkit.learning.controller;

import com.pulkit.learning.repository.UserRepo;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class Controller {
    List<Integer> l1 = new ArrayList<>();

    @GetMapping("/")
    public String homepage(HttpServletRequest req){
        return "Hello userr <br/>" + req.getSession().getId() + "<br/>" + l1;
    }
    // to send token information
    @GetMapping("/csrf-token")
    CsrfToken sendToken(HttpServletRequest req){
        return (CsrfToken) req.getAttribute("_csrf");
    }

    @PostMapping("/add")
    public void addNo(@RequestBody int no){
        l1.add(no);
    }

}
