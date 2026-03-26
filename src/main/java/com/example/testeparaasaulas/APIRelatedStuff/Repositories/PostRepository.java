package com.example.testeparaasaulas.APIRelatedStuff.Repositories;

import com.example.testeparaasaulas.APIRelatedStuff.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Repository
public interface PostRepository extends JpaRepository<Post,Long> {

}
