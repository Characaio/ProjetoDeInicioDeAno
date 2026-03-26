package com.example.testeparaasaulas.APIRelatedStuff.Controllers;

import com.example.testeparaasaulas.APIRelatedStuff.Repositories.PostRepository;
import com.example.testeparaasaulas.APIRelatedStuff.Services.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/_health")
@CrossOrigin(origins = "*")
public class HealthController {

    @Autowired
    private PostRepository postRepository;

    @Value("${spring.application.version}")
    private String Version;

    private final Long StartTime = System.currentTimeMillis();



    private String getUptime(){
        Long Uptime = System.currentTimeMillis() - StartTime;

        Duration d = Duration.ofMillis(Uptime);

        long hours = d.toHours();
        long minutes = d.toMinutesPart();
        long seconds = d.toSecondsPart();

        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    private String getPingValue(Long StartPing){
        return System.currentTimeMillis()-StartPing+"ms";
    }

    private boolean repositoryCheck(){
        try{
            long count =  postRepository.count();
            return true;
        } catch (Exception e){
            return false;
        }
    }

    @GetMapping
    public Map<String,String> health(){
        Long PingStart = System.currentTimeMillis();
        Map<String,String> map = new HashMap<>();
        boolean BdDeImagensOnline = Paths.get("Imagens").toFile().exists();
        boolean RepositorioOnline = repositoryCheck();
        if (RepositorioOnline){
            map.put("Database","UP");
        } else{
            map.put("Database","DOWN");
        }

        if (BdDeImagensOnline){
            map.put("Imagens Database","UP");
        } else{
            map.put("Imagens Database","DOWN");

        }
        String uptime = getUptime();
        String FinalPing = getPingValue(PingStart);
        map.put("Uptime",uptime);
        map.put("PingTime",FinalPing);

        if (RepositorioOnline && BdDeImagensOnline && uptime != null && FinalPing != null){
            map.put("status","UP");
        } else{
            map.put("status","DEGRADED");
        }
        return map;

    }

}
