package com.example.testeparaasaulas.APIRelatedStuff.DTOs.Response;

public class ResponseUsuarioDTO {
    private String email;
    private String senha;

    ResponseUsuarioDTO(
            String Email,
            String Senha
    ){
        this.email = Email;
        this.senha = Senha;
    }

    public String getEmail() {return email;}
    public String getSenha() {return senha;}
}
