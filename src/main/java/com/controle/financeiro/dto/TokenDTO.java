package com.controle.financeiro.dto;

//Não expomos a entidade User
//Evitamos retornar senha sem quere
//Mantemos arquitetura profissional
//Facilitamos manutenção futura

public record TokenDTO(
        String token
) {
}
