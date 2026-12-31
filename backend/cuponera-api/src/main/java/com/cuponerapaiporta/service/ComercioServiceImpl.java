package com.cuponerapaiporta.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cuponerapaiporta.dto.ComercioDTO;
import com.cuponerapaiporta.entity.Comercio;
import com.cuponerapaiporta.repository.ComercioRepository;

@Service
public class ComercioServiceImpl implements ComercioService{
    private final ComercioRepository repository;
    public ComercioServiceImpl(ComercioRepository repository){
        this.repository = repository;
    }

    @Override
    public List<ComercioDTO> obtenerTodos(){
        List<Comercio> comercios = repository.findAll();
        List<ComercioDTO> comercioDTOs = new ArrayList<>();
        for (Comercio c : comercios){
            comercioDTOs.add(convertirDTO(c));
        }
        return comercioDTOs;

    }

    public ComercioDTO convertirDTO(Comercio c){
        //falta definir los valores a devolver
        return new ComercioDTO();
    }
}
