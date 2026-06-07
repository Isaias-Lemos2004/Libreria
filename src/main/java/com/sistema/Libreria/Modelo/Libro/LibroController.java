package com.sistema.Libreria.Modelo.Libro;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Libro")
public class LibroController {

    //Importar metodos crud
    @Autowired
    private LibroService service;

    @PostMapping("/crear")
    public Libro create(@RequestBody Libro libro){
        return service.create(libro);
    }

    @GetMapping("/lista")
    public List<Libro> lista(){
        return service.read();
    }

    @PostMapping("/actualizar/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Integer id,@RequestBody Libro libro){
        return service.update(id,libro);
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id){
        return service.delete(id);
    }
}
