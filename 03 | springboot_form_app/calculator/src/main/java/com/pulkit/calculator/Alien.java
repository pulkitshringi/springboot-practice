// com/pulkit/calculator/Alien.java
package com.pulkit.calculator;

import org.springframework.web.bind.annotation.ModelAttribute;

public class Alien {
    int aId; // alien ID
    String aName; // alien Name

    public int getaId() {
        return aId;
    }

    public void setaId(int aId) {
        this.aId = aId;
    }

    public String getaName() {
        return aName;
    }

    public void setaName(String aName) {
        this.aName = aName;
    }

    @Override
    public String toString() {
        return "Alien{" +
                "aId=" + aId +
                ", aName='" + aName + '\'' +
                '}';
    }
}
