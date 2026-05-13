package com.example.exercio_spring.Repository;

import com.example.exercio_spring.Model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    //Jpa gera automaticamente
    //save(), findAll(), findById()
    //deleteById


}