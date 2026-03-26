package com.example.testeparaasaulas.APIRelatedStuff.DTOs.Request;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class RequestUsuarioDTO {

    private String nome;
    private String email;
    private String senha;

    public RequestUsuarioDTO() {}



    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public String getSenha() {return senha;}
    public void setSenha(String senha) {this.senha = senha;}
}
