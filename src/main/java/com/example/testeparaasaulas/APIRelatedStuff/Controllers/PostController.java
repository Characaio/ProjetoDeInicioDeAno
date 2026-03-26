package com.example.testeparaasaulas.APIRelatedStuff.Controllers;


import com.example.testeparaasaulas.APIRelatedStuff.Beans.SseService;
import com.example.testeparaasaulas.APIRelatedStuff.DTOs.Request.RequestPostDTO;
import com.example.testeparaasaulas.APIRelatedStuff.DTOs.Response.ResponsePostDTO;
import com.example.testeparaasaulas.APIRelatedStuff.Model.Post;
import com.example.testeparaasaulas.APIRelatedStuff.Services.ImageService;
import com.example.testeparaasaulas.APIRelatedStuff.Services.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/post")
public class PostController{
    @Autowired
    private PostService postService;

    @Autowired
    private ImageService imageService;

    @Autowired
    private SseService sseService;

    @GetMapping()
    public List<ResponsePostDTO> findAll(){
        return postService.findAll().stream()
                .map(ResponsePostDTO::converter_de_post)
                .toList();
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponsePostDTO save(
            @RequestPart("post") RequestPostDTO post,
            @RequestPart(value = "imagens",required = false)
            ArrayList<MultipartFile> imagens
    ) {
        ArrayList<String> nomesImagens =  new ArrayList<>();
        nomesImagens.add("Vazio");
        if (imagens != null) {
            nomesImagens = imageService.saveImages(imagens);
        }

        Post _post = postService.save(post,nomesImagens);
        sseService.notifyAllClients("AtualizarPost");
        return ResponsePostDTO.converter_de_post(_post);
    }


    @GetMapping("{id}")
    public ResponsePostDTO findById(@PathVariable Long id){
        return ResponsePostDTO.converter_de_post(postService.findById(id));
    }

    @PatchMapping(value = "{id}", consumes = "multipart/form-data")
    public ResponsePostDTO update(@PathVariable Long id,
                       @RequestPart("post") Post post,
                       @RequestPart(value = "imagens",required = false)  ArrayList<MultipartFile> imagens){

        sseService.notifyAllClients("AtualizarPostUnico"+id);
        Post _post = postService.update(id,post,imagens);
        return ResponsePostDTO.converter_de_post(_post);
    }



    @DeleteMapping("{id}")
    public void delete(@PathVariable Long id){

        postService.delete(id);
        sseService.notifyAllClients("AtualizarPost");
    }
}
