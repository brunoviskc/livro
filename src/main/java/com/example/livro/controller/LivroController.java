package com.example.livro.controller;

import com.example.livro.dto.LivroDto;
import com.example.livro.model.LivroModel;
import com.example.livro.repositories.LivroRepository;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
public class LivroController {

    @Autowired
    LivroRepository livroRepository;

    @GetMapping("/livro")
    public ResponseEntity<List<LivroModel>> getAllLivros(){
        return ResponseEntity.status(HttpStatus.OK).body(livroRepository.findAll());
    }

    @GetMapping("/livro/{id}")
    public ResponseEntity<Object> getOneLivro(@PathVariable UUID id){
        Optional<LivroModel> livro = livroRepository.findById(id);
        if(livro.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Livro não encontrado!");
        }
        return ResponseEntity.status(HttpStatus.OK).body(livro.get());
    }

    @PostMapping("/livro")
    public ResponseEntity<LivroModel>createLivro(@RequestBody @Valid LivroDto livroDto){
        var livroModel = new LivroModel();

        BeanUtils.copyProperties(livroDto, livroModel);

        return ResponseEntity.status(HttpStatus.CREATED).body(livroRepository.save(livroModel));
    }
}

