// com/pulkit/learning/basicApp/Desktop.java
package com.pulkit.learning.basicApp.model;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Computer{
    @Override
    public void compile(){
        System.out.println("Desktop compiles");
    }
}
