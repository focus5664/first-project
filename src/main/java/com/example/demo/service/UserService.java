package com.example.demo.service;

import com.example.demo.pojo.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {
    @Autowired
    private UserRepository repo;
    public List<User> findAll(){
        return repo.findAll();
    }
    public Optional<User> findById(Long id){
        return repo.findById(id);
    }
    public User create(User user){
        return repo.save(user);
    }
    public User update(Long id,User update){
        return repo.findById(id).map(u->{
            u.setName(update.getName());
            u.setEmail(update.getEmail());
            return repo.save(u);
        }).orElseThrow(()->new RuntimeException("User not found:"+id));
    }
    public void delete(Long id){repo.deleteById(id);}
}
