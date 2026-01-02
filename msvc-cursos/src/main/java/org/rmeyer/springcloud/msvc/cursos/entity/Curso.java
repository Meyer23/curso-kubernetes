package org.rmeyer.springcloud.msvc.cursos.entity;

import jakarta.persistence.*;

import lombok.Data;
@Entity
@Table(name = "cursos")
@Data
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
}
