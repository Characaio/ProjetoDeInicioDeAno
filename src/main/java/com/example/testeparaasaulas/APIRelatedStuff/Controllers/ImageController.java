package com.example.testeparaasaulas.APIRelatedStuff.Controllers;


import com.example.testeparaasaulas.APIRelatedStuff.Services.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

@RestController
@RequestMapping("/files")
public class ImageController {

    @Autowired
    private ImageService Imageservice;

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file){
        String filename = Imageservice.save(file);
        return  ResponseEntity.ok("Mandei " + filename);
    }
    @GetMapping("/download")
    public List<String> Pegar_Imagens(){
        return Imageservice.pegar_imagens();
    }

    @GetMapping("/download/{filename}")
    public ResponseEntity<Resource> download(@PathVariable String filename) throws IOException {

        Resource file = Imageservice.load(filename);

        String tipoDoArquivo = Files.probeContentType(file.getFile().toPath());

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(tipoDoArquivo))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=\"" + filename + "\"")
                .body(file);
    }
}
