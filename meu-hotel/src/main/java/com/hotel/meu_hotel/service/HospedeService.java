package com.hotel.meu_hotel.service;

import com.hotel.meu_hotel.model.Hospede;
import com.hotel.meu_hotel.repository.HospedeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospedeService {

    @Autowired
    private HospedeRepository repository;

    public List<Hospede> listarAtivos() {
        return repository.findByStatus("Ativo");
    }

    public Hospede buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Hóspede não encontrado"));
    }

    public void salvar(Hospede hospede) {
        repository.save(hospede);
    }

    public void inativar(Long id) {
        Hospede hospede = buscarPorId(id);
        hospede.setStatus("Inativo");
        repository.save(hospede);
    }
}