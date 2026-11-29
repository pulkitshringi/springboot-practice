// com/pulkit/learning/basicApp/Alien.java
package com.pulkit.learning.basicApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Alien {
    Computer obj;
    int age;

    @Autowired
    public Alien(@Qualifier("desktop") Computer obj, @Value("53") int age){
        this.obj = obj;
        this.age = age;
        obj.compile();
        System.out.println("age is : " + age);
    }
}
