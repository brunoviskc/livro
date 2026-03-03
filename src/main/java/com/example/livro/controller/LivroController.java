package com.example.livro.controller;

import com.example.livro.dto.LivroDto;
import com.example.livro.model.LivroModel;
import com.example.livro.repositories.LivroRepository;
import jakarta.validation.Valid;
import lombok.Data;
import org.apache.coyote.Response;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
public class LivroController {

    @Autowired
    LivroRepository livroRepository;

    @GetMapping("/livro")
    public ResponseEntity<List<LivroModel>> getAllLivros(){
        List<LivroModel> livroModelList = livroRepository.findAll();
        if(!livroModelList.isEmpty()){
            for(LivroModel livroModel : livroModelList){
                UUID id = livroModel.getId();
                livroModel.add(linkTo(methodOn(LivroController.class).getOneLivro(id)).withSelfRel());
            }
        }
        return ResponseEntity.status(HttpStatus.OK).body(livroRepository.findAll());
    }

    @GetMapping("/livro/{id}")
    public ResponseEntity<Object> getOneLivro(@PathVariable UUID id){
        Optional<LivroModel> livro = livroRepository.findById(id);
        if(livro.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Livro não encontrado!");
        }
        livro.get().add(linkTo(methodOn(LivroController.class).getAllLivros()).withRel("Lista de Livros!!"));
        return ResponseEntity.status(HttpStatus.OK).body(livro.get());
    }

    @PostMapping("/livro")
    public ResponseEntity<LivroModel>createLivro(@RequestBody @Valid LivroDto livroDto){
        var livroModel = new LivroModel();

        BeanUtils.copyProperties(livroDto, livroModel);

        return ResponseEntity.status(HttpStatus.CREATED).body(livroRepository.save(livroModel));
    }

    @PutMapping("/livro/{id}")
    public ResponseEntity<Object>updateLivro(@PathVariable UUID id, @RequestBody @Valid LivroDto livroDto){
        Optional<LivroModel> livro = livroRepository.findById(id);

        if(livro.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Livro não encontrado!");
        }
        var livroModel = livro.get();

        BeanUtils.copyProperties(livroDto, livroModel);

        return ResponseEntity.status(HttpStatus.OK).body(livroRepository.save(livroModel));
    }

    @DeleteMapping("/livro/{id}")
    public ResponseEntity<Object>deleteLivro(@PathVariable UUID id){
        Optional<LivroModel> livro = livroRepository.findById(id);
        if(livro.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Livro não encontrado!");
        }
        livroRepository.delete(livro.get());
        return ResponseEntity.status(HttpStatus.OK).body("Livro excluido com sucesso!");
    }

}

