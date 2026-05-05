package com.maia.vinicius.challenge_crud_clients.dtos;

import java.time.LocalDate;

import com.maia.vinicius.challenge_crud_clients.entities.Client;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ClientDTO {
    
    private Long id;

    @NotBlank(message = "Nome não pode estar vazio.")
    private String name;
    private String cpf;

    private Double income;

    @PastOrPresent (message = "A data de nascimento deve ser uma data válida.")
    private LocalDate birthDate;
    private Integer children;

    public ClientDTO(Client client) {
        this.id = client.getId();
        this.name = client.getName();
        this.cpf = client.getCpf();
        this.income = client.getIncome();
        this.birthDate = client.getBirthDate();
        this.children = client.getChildren();
    }
    
}
