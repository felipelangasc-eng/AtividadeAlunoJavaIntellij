package com.example.exercio_spring.Servece;

import com.example.exercio_spring.Model.Aluno;
import com.example.exercio_spring.Repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class AlunoService {

    private final AlunoRepository repository;

    //read
    public List<Aluno> listar() { return repository.findAll(); }

    public Aluno buscarPorId(long id) {
        return repository.findById(id).orElseThrow(()-> new RuntimeException("Aluno não encontrado."));

    }

    public Aluno salvar (Aluno aluno) {
        return repository.save(aluno);

    }

    public Aluno atualizar (Long id, Aluno dados) {

        Aluno aluno = buscarPorId(id);
        aluno.setNome(dados.getNome());
        aluno.setMatricula(dados.getMatricula());
        aluno.setCurso(dados.getCurso());
        return repository.save(aluno);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }

}
