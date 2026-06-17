package com.its.gestionelibreriadb.controller;

import com.its.gestionelibreriadb.dto.LibreriaDto;
import com.its.gestionelibreriadb.error.ErroreValidazioneException;

import com.its.gestionelibreriadb.service.LibreriaService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController

@RequestMapping("/api/libreria")

public class LibreriaController {

    @Autowired
    private LibreriaService libreriaService;

    @GetMapping("/get-all")
    public ResponseEntity<List<LibreriaDto>> getAll(
            @RequestParam(required = false) String titolo,
            @RequestParam(required = false) String autore,
            @RequestParam(required = false) String isbn
    ) throws ErroreValidazioneException {


        List<LibreriaDto> risultato = libreriaService.stampatutti(titolo, autore, isbn);
        return ResponseEntity.ok(risultato);
    }


    @PostMapping("/salva")
    public ResponseEntity<String> salvaOAggiornaLibro(@RequestBody LibreriaDto libroDto) throws ErroreValidazioneException {
        String messaggio = libreriaService.createUpdateLibro(libroDto);
        return ResponseEntity.ok(messaggio);
    }


    @DeleteMapping("/cancella/{id}")
    public ResponseEntity<String> eliminaLibro(@PathVariable Long id) {
        String messaggio = libreriaService.cancellaLibro(id);
        return ResponseEntity.ok(messaggio);
    }
}





