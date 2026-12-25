package com.pulkit.learning.service;

import com.pulkit.learning.model.User;
import com.pulkit.learning.model.UserPrincipal;
import com.pulkit.learning.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService{
    @Autowired
    UserRepo userRepo;

    @Override
    // this parameter username comes from the username that the user will give from web or postman
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       User user = userRepo.findByUsername(username);
       if(user==null){
           System.out.println("404 error");
           throw new UsernameNotFoundException("404 error");
       }
       else {
           return new UserPrincipal(user);
       }
    }
}
