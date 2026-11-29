// com/pulkit/learning/basicApp/Alien.java
package com.pulkit.learning.basicApp.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Alien {
    Computer obj;
    @Value("1500")
    public int age;

    public Computer getObj() {
        return obj;
    }

    @Autowired
    @Qualifier("laptop")
    public void setObj(Computer obj) {
        this.obj = obj;
    }
}
