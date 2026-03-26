package com.example.testeparaasaulas.APIRelatedStuff.Model;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.List;
@JsonPropertyOrder({"id","title","conteudo","criador","tags","imagens"})
@Entity
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, columnDefinition = "TEXT")
    private String title;

    @Column(nullable=false, columnDefinition = "TEXT")
    private String conteudo;

    @ElementCollection
    @CollectionTable(name = "post_imagens", joinColumns = @JoinColumn(name = "post_id"))
    @Column(name="imagens", columnDefinition = "TEXT")
    private List<String> imagens = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "post_tags", joinColumns = @JoinColumn(name = "post_id"))
    @Column(name = "tag", columnDefinition = "TEXT")
    private List<String> tags;


    @Column(nullable=false, columnDefinition = "TEXT")
    private String criador;

    @Column(columnDefinition = "TIMESTAMP")
    private LocalDateTime data;

    public Post() {
    }

    @JsonCreator
    public Post(
            @JsonProperty("title") String title,
            @JsonProperty("date") LocalDateTime data,
            @JsonProperty("conteudo") String conteudo,
            @JsonProperty("criador") String criador,
            @JsonProperty("tags") List<String> tags
            ) {
        id = null;
        this.title = title;
        this.conteudo = conteudo;
        this.criador = criador;
        this.tags = tags;
        this.data = data;
    }


    public Post(
            Long id,
            String title,
            String conteudo,
            List<String> imagens,
            String criador,
            List<String> tags,
            LocalDateTime data) {
        this.id = id;
        this.title = title;
        this.conteudo = conteudo;
        this.imagens = imagens;
        this.criador = criador;
        this.tags = tags;
        this.data = data;
    }

    public static Post empty() {
        return new Post();
    }

    public void setId(Long id) {this.id = id;}
    public Long getId() {return id;}

    public void setTitle(String title) {this.title = title;}
    public String getTitle() {return title;}

    public void setConteudo(String conteudo) {this.conteudo = conteudo;}
    public String getConteudo() {return conteudo;}

    public void setImagens(List<String> imagens) {this.imagens = imagens;}
    public List<String> getImagens() {return imagens;}

    public void setCriador(String criador) {this.criador = criador;}
    public String getCriador() {return criador;}

    public void setTags(List<String> tags) {this.tags = tags;}
    public List<String> getTags() {return tags;}

    public void setDataDeCriacao(LocalDateTime data) {this.data = data;}
    public LocalDateTime getDataDeCriacao() {return data;}
}
