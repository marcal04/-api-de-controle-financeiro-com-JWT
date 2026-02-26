package com.controle.financeiro.repository;

//JpaRepository<User, Long> → já cria CRUD automático
//findByEmail → Spring gera a query sozinho
//Optional → evita NullPointerException

import com.controle.financeiro.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
