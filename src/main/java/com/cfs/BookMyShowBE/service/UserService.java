package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.entity.User;
import com.cfs.BookMyShowBE.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //1.Resister User
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    // find user by id
    public Optional<User> getUserById(Long id){
        return userRepository.findById(id);
    }

    // find all user
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    // find user by email
    public Optional<User> findByEmail(String email){
        return userRepository.findByEmail(email);
    }

    //update user
    public User updateUser(Long id,User updateUser){
        User  existingUser= userRepository.findById(id)
                .orElseThrow(()->new RuntimeException("User not found"));

        existingUser.setPhone(updateUser.getPhone());
        existingUser.setEmail(updateUser.getEmail());
        existingUser.setName(updateUser.getName());

        return userRepository.save(existingUser);
    }

    // delete user
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

    //check email exist
    public boolean isEmailExisted(String email){
        return userRepository.existsByEmail(email);
    }


}
