// com/pulkit/learning/basicApp/Laptop.java
package com.pulkit.learning.basicApp.model;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary // Qualifier takes precedence here
public class Laptop implements Computer{
    @Override
    public void compile(){
        System.out.println("laptop compiles");
    }
}
