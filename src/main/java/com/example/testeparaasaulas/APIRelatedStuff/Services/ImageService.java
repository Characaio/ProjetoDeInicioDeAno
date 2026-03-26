package com.example.testeparaasaulas.APIRelatedStuff.Services;


import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ImageService {
    //private ImageRespository imageRespository;
    private final Path root = Paths.get("Imagens");
    public List<String> pegar_imagens(){
        try {
            return Files.list(root)
                    .map(path -> path.getFileName().toString())
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public ArrayList<String> saveImages(ArrayList<MultipartFile> imagens) {
        ArrayList<String> nomeDasImagens = new ArrayList<>();
        for (MultipartFile file : imagens) {
            nomeDasImagens.add(save(file));
        }

        return nomeDasImagens;
    }

    public String save(MultipartFile file){
        String filename;
        try{
            if (file.isEmpty()) {
                throw new RuntimeException("Vazio");
            }
                filename = file.getOriginalFilename();

                Path destination = root.resolve(filename);
                Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e){
            throw new RuntimeException("merda ", e);
        }
        return filename;
}

public Resource load(String filename) {
        try {
            Path file = root.resolve(filename);

            if (!Files.exists(file)) {
                throw new RuntimeException("Arquivo não encontrado");
            }

            return new UrlResource(file.toUri());

        } catch (MalformedURLException e) {
            throw new RuntimeException("Erro ao carregar arquivo", e);
        }
    }
}
