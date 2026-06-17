package com.its.gestionelibreriadb.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LibreriaDto {
    private Long id;
    private String titolo;
    private String autore;
    private String isbn;
    private String categoria;
    private Integer annoDiPubblicazione;
    private Double prezzo;


}
