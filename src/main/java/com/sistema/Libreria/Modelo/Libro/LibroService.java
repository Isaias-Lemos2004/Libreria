package com.sistema.Libreria.Modelo.Libro;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository repo;

    //Metodos crud

    private long generarIsbn13(){
        long numeroGenerado;
        }

    public Libro create(Libro libro){
        return repo.save(libro);
    }

    public List<Libro> read(){
        return repo.findAll();
    }

    public ResponseEntity<Libro> update( Integer id,Libro libro){
        return repo.findById(id).
                map(productoExistente -> {
                    productoExistente.setTitulo(libro.getTitulo());
                    productoExistente.setAutor(libro.getAutor());
                    productoExistente.setIsbn(libro.getIsbn());
                    productoExistente.setStock(libro.getStock());
                   Libro libroActualizado= repo.save(libro);
                   return ResponseEntity.ok(libroActualizado);
                }).orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<Void> delete(Integer id){
         if(repo.existsById(id)){
              repo.deleteById(id);
         return ResponseEntity.noContent().build();//Emite confirmacion 204
         }
         return ResponseEntity.notFound().build();//Emite error 404

    }

}
