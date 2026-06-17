package com.its.gestionelibreriadb.repository;

import com.its.gestionelibreriadb.entity.Libreria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface LibreriaRepository extends JpaRepository <Libreria,Long>{

}
