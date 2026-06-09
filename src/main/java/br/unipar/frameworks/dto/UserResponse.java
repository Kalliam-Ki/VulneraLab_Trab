package br.unipar.frameworks.dto;

import br.unipar.frameworks.model.User;

// DTO que retorna os dados do usuário SEM a senha

public record UserResponse(
    Long id,
    String name,
    String email,
    String role
) {
    public UserResponse(User user) {
        this(user.getId(), user.getName(), user.getEmail(), user.getRole());
    }
}