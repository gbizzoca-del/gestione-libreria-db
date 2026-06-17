package com.its.gestionelibreriadb.error;



import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
    public class ErrorResponse {
        private LocalDateTime timestamp;
        private int status;       // Es. 404, 400, 500
        private String error;     // Nome dello stato HTTP (es. "Not Found")
        private String message;   // Messaggio descrittivo personalizzato
        private String path;

    }

