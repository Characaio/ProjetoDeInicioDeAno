package com.example.testeparaasaulas.APIRelatedStuff.Model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String nome;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String email;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String senha;

    @JsonCreator
    Usuario(
            @JsonProperty("nome")String Nome,
            @JsonProperty("email")String Email,
            @JsonProperty("senha")String Senha
    ){
        this.nome = Nome;
        this.email = Email;
        this.senha = Senha;
    }

    public Usuario() {

    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}

    public String getEmail() {return email;}
    public void setEmail(String Email) {this.email = Email;}

    public String getSenha() {return senha;}
    public void setSenha(String Senha) {this.senha = Senha;}

}
