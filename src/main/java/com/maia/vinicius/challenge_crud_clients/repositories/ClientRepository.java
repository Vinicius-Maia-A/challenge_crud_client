package com.maia.vinicius.challenge_crud_clients.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maia.vinicius.challenge_crud_clients.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
    
}
