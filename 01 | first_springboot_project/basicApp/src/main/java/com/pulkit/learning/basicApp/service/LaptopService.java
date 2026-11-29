// com/pulkit/learning/basicApp/service/LaptopService.java
package com.pulkit.learning.basicApp.service;

import com.pulkit.learning.basicApp.model.Laptop;
import com.pulkit.learning.basicApp.repo.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {
    @Autowired
    private LaptopRepository repo;

    public void addLaptop(Laptop lap){
        repo.save(lap);
    }

    // as service layer can do any processing
    public boolean isGoodForProg(Laptop lap){
        return true; // default for now
}
}
