package br.unipar.frameworks.dto;

import br.unipar.frameworks.model.Comment;

import java.time.LocalDateTime;

// DTO que retorna comentários sem o objeto Product completo

public record CommentResponse(
    Long id,
    String text,
    Long productId,
    String authorName,
    LocalDateTime createdAt
) {
    public CommentResponse(Comment comment) {
        this(
            comment.getId(),
            comment.getText(),
            comment.getProduct() != null ? comment.getProduct().getId() : null,
            comment.getAuthor() != null ? comment.getAuthor().getName() : "Desconhecido",
            comment.getCreatedAt()
        );
    }
}