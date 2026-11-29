// com/pulkit/learning/basicApp/repo/LaptopRepository.java
package com.pulkit.learning.basicApp.repo;

import com.pulkit.learning.basicApp.model.Laptop;
import org.springframework.stereotype.Repository;

@Repository
public class LaptopRepository {
    public void save(Laptop lap){
        System.out.println("Saved in database.");
    }
}
