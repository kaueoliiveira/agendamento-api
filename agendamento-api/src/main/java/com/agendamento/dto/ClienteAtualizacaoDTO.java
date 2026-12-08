package com.agendamento.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ClienteAtualizacaoDTO {
    @NotBlank(message = "O nome é obrigatório!")
    private String nome;
    @Email(message = "O e-mail é inválido!")
    @NotBlank(message = "O e-mail é obrigatório!")
    private String email;
    @NotBlank(message = "O telefone é obrigatório!")
    @Size(min = 10,max = 15,message = "telefone inválido!")
    private String telefone;

//Getters e Setters


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

//Construtor vazio


    public ClienteAtualizacaoDTO() {
    }

//Construtor


    public ClienteAtualizacaoDTO(String email, String nome, String telefone) {
        this.email = email;
        this.nome = nome;
        this.telefone = telefone;
    }
}
