package com.devryan34.usuario.infrastructure.repository;


import com.devryan34.usuario.infrastructure.entitys.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelefoneRepository extends JpaRepository<Telefone, Long> {
}
