package com.gestion_eventos.gestion_ventos_registro_asistentes.repositoy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gestion_eventos.gestion_ventos_registro_asistentes.entities.Rol;

@Repository
public interface RolRepository extends JpaRepository<Rol, Integer> {

}
