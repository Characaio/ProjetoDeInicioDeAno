package com.example.testeparaasaulas.APIRelatedStuff.Services;

import com.example.testeparaasaulas.APIRelatedStuff.DTOs.Request.RequestPostDTO;
import com.example.testeparaasaulas.APIRelatedStuff.Model.Post;
import com.example.testeparaasaulas.APIRelatedStuff.Repositories.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private ImageService imageService;

    public Post save(RequestPostDTO postDTO, ArrayList<String> Imagens) {
        Post post = RequestPostDTO.DTO_para_post(postDTO);
        post.setId(null);
        post.setImagens(Imagens);
        return postRepository.save(post);
    }

    public List<Post> findAll(){
        return postRepository.findAll();
    }

    public Post findById(Long id){
        return postRepository.findById(id).orElse(null);
    }

    public Post update(Long id, Post post,ArrayList<MultipartFile> Imagens) {
        Post postParaAtualizar = postRepository.findById(id).orElse(null);

        if (postParaAtualizar == null) {
            return null;
        }
        if (post.getTitle() != null) {
            postParaAtualizar.setTitle(post.getTitle());
        }
        if (post.getConteudo() != null) {
            postParaAtualizar.setConteudo(post.getConteudo());
        }
        if (post.getCriador() != null) {
            postParaAtualizar.setCriador(post.getCriador());
        }
        if (post.getTags() != null) {
            postParaAtualizar.setTags(post.getTags());
        }
        if (Imagens != null) {
            ArrayList<String> nomesImagens = imageService.saveImages(Imagens);
            if (postParaAtualizar.getImagens() != nomesImagens) {
                postParaAtualizar.setImagens(nomesImagens);
            }
        }

        return postRepository.save(postParaAtualizar);
    }

    public void delete(Long id){
        postRepository.delete(findById(id));
    }
}
