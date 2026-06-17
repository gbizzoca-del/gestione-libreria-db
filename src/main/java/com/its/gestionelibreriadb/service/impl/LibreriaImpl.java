package com.its.gestionelibreriadb.service.impl;


import com.its.gestionelibreriadb.dto.LibreriaDto;
import com.its.gestionelibreriadb.entity.Libreria;
import com.its.gestionelibreriadb.error.ErroreValidazioneException;
import com.its.gestionelibreriadb.error.RisorsaNonTrovataException;
import com.its.gestionelibreriadb.repository.LibreriaRepository;
import com.its.gestionelibreriadb.service.LibreriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibreriaImpl implements LibreriaService {

@Autowired
    private LibreriaRepository libreriaRepository;

    @Override
    public List<LibreriaDto> stampatutti(String titolo, String autore, String isbn) throws ErroreValidazioneException {

        // 1. Prendi tutti i libri dal database
        List<Libreria> tuttiILibri = libreriaRepository.findAll();

        if (tuttiILibri.isEmpty()) {
            throw new RisorsaNonTrovataException("Il database è vuoto.");
        }

        List<Libreria> libriFiltrati = new ArrayList<>();


        for (Libreria libro : tuttiILibri) {
            boolean match = true;

            // Filtro Titolo
            if (titolo != null && !titolo.isBlank()) {
                if (libro.getTitolo() == null || !libro.getTitolo().toLowerCase().contains(titolo.toLowerCase())) {
                    match = false;
                }
            }


            if (autore != null && !autore.isBlank()) {
                if (libro.getAutore() == null || !libro.getAutore().toLowerCase().contains(autore.toLowerCase())) {
                    match = false;
                }
            }


            if (isbn != null && !isbn.isBlank()) {
                if (!isbn.equals(libro.getIsbn())) {
                    match = false;
                }
            }


            if (match) {
                libriFiltrati.add(libro);
            }
        }

        if (libriFiltrati.isEmpty()) {
            throw new RisorsaNonTrovataException("Nessun libro corrisponde ai criteri inseriti.");
        }


        List<LibreriaDto> risultatoDto = new ArrayList<>();
        for (Libreria p : libriFiltrati) {
            LibreriaDto dto = new LibreriaDto();
            dto.setId(p.getId());
            dto.setTitolo(p.getTitolo());
            dto.setAutore(p.getAutore());
            dto.setIsbn(p.getIsbn());
            dto.setCategoria(p.getCategoria());
            dto.setAnnoDiPubblicazione(p.getAnnoDiPubblicazione());
            dto.setPrezzo(p.getPrezzo());
            risultatoDto.add(dto);
        }

        return risultatoDto;
    }
    @Override
    public String createUpdateLibro(LibreriaDto libroDto) throws ErroreValidazioneException {
        String msg = "";

        if (libroDto.getId() != null) {
            Libreria libreria = libreriaRepository.findById(libroDto.getId())
                    .orElseThrow(() -> new RisorsaNonTrovataException("Libro con ID " + libroDto.getId() + " non trovato nel database."));

            gestoreValidazioni(libroDto);

            libreria.setTitolo(libroDto.getTitolo());
            libreria.setAutore(libroDto.getAutore());
            libreria.setIsbn(libroDto.getIsbn());
            libreria.setCategoria(libroDto.getCategoria());
            libreria.setAnnoDiPubblicazione(libroDto.getAnnoDiPubblicazione());
            libreria.setPrezzo(libroDto.getPrezzo());

            libreriaRepository.save(libreria);
            msg = "Libro modificato con successo!";
        } else {
            gestoreValidazioni(libroDto);

            Libreria nuovaLibreria = new Libreria();

            nuovaLibreria.setTitolo(libroDto.getTitolo());
            nuovaLibreria.setAutore(libroDto.getAutore());
            nuovaLibreria.setIsbn(libroDto.getIsbn());
            nuovaLibreria.setCategoria(libroDto.getCategoria());
            nuovaLibreria.setAnnoDiPubblicazione(libroDto.getAnnoDiPubblicazione());
            nuovaLibreria.setPrezzo(libroDto.getPrezzo());

            libreriaRepository.save(nuovaLibreria);
            msg = "Libro creato con successo a mano!";
        }
        return msg;
    }

    @Override
    public String cancellaLibro(Long id) {
        Libreria libro = libreriaRepository.findById(id)
                .orElseThrow(() -> new RisorsaNonTrovataException("Impossibile cancellare: Libro con ID " + id + " non trovato nel database."));

        libreriaRepository.delete(libro);
        return "Il libro \"" + libro.getTitolo() + "\" è stato eliminato con successo!";
    }

    private void gestoreValidazioni(LibreriaDto libroDto) throws ErroreValidazioneException {
        if (libroDto.getTitolo() == null || libroDto.getTitolo().isBlank()) {
            throw new ErroreValidazioneException("Il campo titolo deve essere valorizzato");
        }
        if (libroDto.getAutore() == null || libroDto.getAutore().isBlank()) {
            throw new ErroreValidazioneException("Il campo autore deve essere valorizzato");
        }
        if (libroDto.getIsbn() == null || libroDto.getIsbn().isBlank()) {
            throw new ErroreValidazioneException("Il campo ISBN deve essere valorizzato");
        }
    }
}