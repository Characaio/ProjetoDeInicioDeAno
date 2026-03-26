package com.example.testeparaasaulas.APIRelatedStuff.DTOs.Request;

import com.example.testeparaasaulas.APIRelatedStuff.Model.Post;

import java.time.LocalDateTime;
import java.util.List;

public class RequestPostDTO {
    String title;
    String conteudo;
    List<String> imagens;
    List<String> tags;
    String criador;

    public RequestPostDTO(
            String title,
            String conteudo,
            List<String> imagens,
            String criador,
            List<String> tags) {
        this.title = title;
        this.conteudo = conteudo;
        this.imagens = imagens;
        this.criador = criador;
        this.tags = tags;
    }
    public String getTitle() { return title; }
    public String getConteudo() { return conteudo; }
    public List<String> getImagens() { return imagens; }
    public List<String> getTags() { return tags; }
    public String getCriador() { return criador; }

    public static Post DTO_para_post(RequestPostDTO PostDTO){
        return new Post(
                PostDTO.getTitle(),
                LocalDateTime.now(),
                PostDTO.getConteudo(),
                PostDTO.getCriador(),
                PostDTO.getTags()

        );
    }
}
