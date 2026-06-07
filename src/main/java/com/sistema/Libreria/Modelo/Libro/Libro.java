package com.sistema.Libreria.Modelo.Libro;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Libro {
       @Id
       @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer idLibro;
       private String titulo;
       private String autor;

       //Hace q la columna sea unique y sin valor nulo
       @Column(unique = true,nullable = false)
       private long isbn;

       private int stock;

}
