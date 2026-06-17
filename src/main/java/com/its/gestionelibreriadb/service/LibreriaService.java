package com.its.gestionelibreriadb.service;

import com.its.gestionelibreriadb.dto.LibreriaDto;
import com.its.gestionelibreriadb.error.ErroreValidazioneException;

import java.util.List;

public interface LibreriaService {





    List<LibreriaDto> stampatutti(String titolo, String autore, String isbn) throws ErroreValidazioneException;

    String createUpdateLibro(LibreriaDto libroDto) throws ErroreValidazioneException;


    String cancellaLibro(Long id);
}
