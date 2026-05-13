package com.example.exercio_spring.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Aluno")
@Data
@NoArgsConstructor
@AllArgsConstructor


public class Aluno {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String curso;
    private String matricula;


}