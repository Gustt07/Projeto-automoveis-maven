package com.ueg.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ueg.model.Marca;


@Repository
public interface MarcaRepository extends JpaRepository<Marca, Long> {

}