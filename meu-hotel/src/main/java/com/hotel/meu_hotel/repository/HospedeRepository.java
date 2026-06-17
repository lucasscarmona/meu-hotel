package com.hotel.meu_hotel.repository;

import com.hotel.meu_hotel.model.Hospede;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HospedeRepository extends JpaRepository<Hospede, Long> {
    List<Hospede> findByStatus(String status);
}