package com.agendamento.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TrocaSenhaDTO {

//Atributos

    @NotBlank(message = "A senha atual é obrigatória!")
    private String senhaAtual;
    @Size(min = 6,message = "A senha deve ter no minimo 6 caracteres")
    @NotBlank(message = "A nova senha é obrigatória!")
    private String senhaNova;

//Getters e Setters


    public String getSenhaAtual() {
        return senhaAtual;
    }

    public void setSenhaAtual(String senhaAtual) {
        this.senhaAtual = senhaAtual;
    }

    public String getSenhaNova() {
        return senhaNova;
    }

    public void setSenhaNova(String senhaNova) {
        this.senhaNova = senhaNova;
    }
}
