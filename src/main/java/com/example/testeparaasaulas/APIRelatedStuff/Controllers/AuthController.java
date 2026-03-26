package com.example.testeparaasaulas.APIRelatedStuff.Controllers;

import com.example.testeparaasaulas.APIRelatedStuff.DTOs.Request.RequestUsuarioDTO;
import com.example.testeparaasaulas.APIRelatedStuff.Model.Usuario;
import com.example.testeparaasaulas.APIRelatedStuff.Repositories.UserRepository;
import com.example.testeparaasaulas.APIRelatedStuff.Security.JWTService;
import org.apache.coyote.http11.filters.SavedRequestInputFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    JWTService jwtService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RequestUsuarioDTO requestUsuarioDTO) {

        if (userRepository.findByEmail(requestUsuarioDTO.getEmail())!=null) {
            return ResponseEntity
                    .badRequest()
                    .body("Email ja Cadastrado");
        }
        Usuario usuario = new Usuario();
        usuario.setNome(requestUsuarioDTO.getNome());
        usuario.setEmail(requestUsuarioDTO.getEmail());
        usuario.setSenha(passwordEncoder.encode(requestUsuarioDTO.getSenha()));

        userRepository.save(usuario);

        String token = jwtService.generateToken(usuario.getEmail());

        Map<String,String> response = new HashMap<>();
        response.put("token",token);

        return ResponseEntity.ok(response);
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody RequestUsuarioDTO usuario){
        Usuario userEncontrado = userRepository.findByEmail(usuario.getEmail());
        if(userEncontrado == null){
            return ResponseEntity.status(401).build();
        }
        if (passwordEncoder.matches(usuario.getSenha(), userEncontrado.getSenha())){
            String token = jwtService.generateToken(userEncontrado.getEmail());
            Map<String,String> response = new HashMap<>();
            response.put("token",token);
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(401).build();
    }


}
