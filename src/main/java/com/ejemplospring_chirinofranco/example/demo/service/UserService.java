package com.ejemplospring_chirinofranco.example.demo.service;

import com.ejemplospring_chirinofranco.example.demo.model.User;
import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(Long id);
    User createUser(User user);

}