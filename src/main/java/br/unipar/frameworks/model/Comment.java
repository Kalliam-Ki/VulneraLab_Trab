package br.unipar.frameworks.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 2000)
    private String text;

    @ManyToOne
    @JsonIgnore  // Não serializa o produto inteiro para evitar vazamento
    private Product product;

    @ManyToOne
    private User author;      // Autor do comentário

    private LocalDateTime createdAt; // Data de criação
}