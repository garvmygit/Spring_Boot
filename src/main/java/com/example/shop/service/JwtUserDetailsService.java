package com.example.shop.service;

import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.*;
import com.example.shop.repository.UserRepository;
import com.example.shop.model.User;
import java.util.Collections;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class JwtUserDetailsService implements UserDetailsService {
    @Autowired UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
      User u = userRepo.findByUsername(username)
              .orElseThrow(() -> new UsernameNotFoundException("Not found"));
      return new org.springframework.security.core.userdetails.User(u.getUsername(), u.getPassword(), Collections.emptyList());
    }
}
