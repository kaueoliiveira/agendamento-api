package com.agendamento.dto;

import com.agendamento.validation.ValidCpf;
import jakarta.validation.constraints.*;

public class ProfissionalAtualizacaoDTO {
    @NotBlank(message = "O nome é obrigatório!")
    private String nome;
    @Email(message = "O e-mail é inválido! ")
    @NotBlank(message = "O e-mail é obrigatório!")
    private String email;
    @ValidCpf
    @NotBlank(message = "O CPF é obrigatório!")
    private String cpf;
    @Min(value = 5,message = "O minimo é 5 minutos") @Max(value = 480,message = "o maximo é 480 minutos")
    private Integer duracaoAtendimento;

//Getters e Setter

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

    public Integer getDuracaoAtendimento() {
        return duracaoAtendimento;
    }

    public void setDuracaoAtendimento(Integer duracaoAtendimento) {
        this.duracaoAtendimento = duracaoAtendimento;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

//Construtor


    public ProfissionalAtualizacaoDTO() {
    }

    public ProfissionalAtualizacaoDTO(String nome, Integer duracaoAtendimento, String cpf, String email) {
        this.nome = nome;
        this.duracaoAtendimento = duracaoAtendimento;
        this.cpf = cpf;
        this.email = email;
    }
}
