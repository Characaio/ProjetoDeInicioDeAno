package com.example.testeparaasaulas.APIRelatedStuff.DTOs.Response;

import java.time.LocalDateTime;
import java.util.List;
import com.example.testeparaasaulas.APIRelatedStuff.Model.Post;

public class ResponsePostDTO {
    private Long id;
    private String title;
    private String conteudo;
    private List<String> imagens;
    private List<String> tags;
    private String criador;
    private LocalDateTime dataDeCriação;

    public ResponsePostDTO(
            Long id,
            String title,
            String conteudo,
            String criador,
            List<String> imagens,
            List<String> tags,
            LocalDateTime data) {
        this.id = id;
        this.title = title;
        this.conteudo = conteudo;
        this.criador = criador;
        this.imagens = imagens;
        this.tags = tags;
        this.dataDeCriação = data;
    }

    public static ResponsePostDTO converter_de_post(Post post){
        return new ResponsePostDTO(
                post.getId(),
                post.getTitle(),
                post.getConteudo(),
                post.getCriador(),
                post.getImagens(),
                post.getTags(),
                post.getDataDeCriacao()
        );
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getConteudo() {
        return conteudo;
    }

    public List<String> getImagens() {
        return imagens;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCriador() {
        return criador;
    }

    public LocalDateTime getDataDeCriacao() {
        return dataDeCriação;
    }
}
