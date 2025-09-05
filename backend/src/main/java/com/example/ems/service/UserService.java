
package com.example.ems.service;

import com.example.ems.exception.BadRequestException;
import com.example.ems.exception.NotFoundException;
import com.example.ems.model.User;
import com.example.ems.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> listUsers(){
        return userRepository.findAll();
    }

    public User addUser(User user){
        if(userRepository.existsByEmail(user.getEmail())){
            throw new BadRequestException("Email already in use: " + user.getEmail());
        }
        return userRepository.save(user);
    }

    public void deleteUser(Long id){
        if(!userRepository.existsById(id)){
            throw new NotFoundException("User not found: " + id);
        }
        userRepository.deleteById(id);
    }
}
