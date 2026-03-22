package com.exercicios.exercicio9.service;

import com.exercicios.exercicio9.entity.Projeto;
import com.exercicios.exercicio9.repository.ProjetoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjetoService {

    private final ProjetoRepository projetoRepository;

    public ProjetoService(ProjetoRepository projetoRepository) {
        this.projetoRepository = projetoRepository;
    }

    public Projeto getById(Long id) {
        return projetoRepository.findById(id).orElseThrow(()-> new RuntimeException("Projeto nao encontrado"));
    }

    public List<Projeto> getAll(){
        return projetoRepository.findAll();
    }

    public Projeto save(Projeto Projeto){
        return projetoRepository.save(Projeto);
    }

    public void deleteById(Long id){
        projetoRepository.deleteById(id);
    }


}
