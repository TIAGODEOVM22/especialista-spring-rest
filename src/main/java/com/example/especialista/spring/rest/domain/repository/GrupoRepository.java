package com.example.especialista.spring.rest.domain.repository;

import com.example.especialista.spring.rest.domain.model.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrupoRepository extends JpaRepository<Grupo, Long> {


}
