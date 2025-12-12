package com.example.demo.controller;

import com.example.demo.pojo.User;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService service;
    @GetMapping
    public List<User> list(){
        return service.findAll();
    }
    @GetMapping("{id}")
    public ResponseEntity get(@PathVariable Long id){
        return service.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public ResponseEntity<User> create(@Valid @RequestBody User user){
        User saved=service.create(user);
        return ResponseEntity.created(URI.create("/api/users/"+saved.getId())).body(saved);
    }
    @PutMapping("{id")
    public ResponseEntity<User> update(@PathVariable Long id,@Valid @RequestBody User user){
        try{
            User updated=service.update(id,user);
            return ResponseEntity.ok(updated);
        }catch(RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
