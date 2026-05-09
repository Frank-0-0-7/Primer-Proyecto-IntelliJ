package com.ejemplospring_chirinofranco.example.demo.repository;

import com.ejemplospring_chirinofranco.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Métodos personalizados (si son necesarios)

}