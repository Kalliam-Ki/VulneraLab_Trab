package br.unipar.frameworks.controller;

import br.unipar.frameworks.dto.UserResponse;
import br.unipar.frameworks.model.User;
import br.unipar.frameworks.repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<UserResponse> listUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserResponse::new)
                .toList();
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable Long id) {
        User user = userRepository.findById(id).orElseThrow();
        return new UserResponse(user);
    }

    @GetMapping("/search-safe")
    public List<UserResponse> safeSearch(@RequestParam String term) {
        // Método já seguro, apenas nomeado o parâmetro 
        return userRepository.safeSearchByName(term)
                .stream()
                .map(UserResponse::new)
                .toList();
    }

    @GetMapping("/search-unsafe")
    public List<UserResponse> unsafeSearch(@RequestParam String term) {
        // Corrigido: ele usa o parâmetro nomeado em vez de concatenar JPQL
        String jpql = "select u from User u where lower(u.name) like lower(concat('%', :term, '%'))";
        return entityManager.createQuery(jpql, User.class)
                .setParameter("term", term)  // prevenção contra injeção
                .getResultList()
                .stream()
                .map(UserResponse::new)
                .toList();
    }
}