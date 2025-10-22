package org.tu.biblioteca.domain;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "queja")
public class Queja {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombreCliente;
    private String email;
    private String telefono;
    private String asunto;
    private String mensaje;
    
    @Enumerated(EnumType.STRING)
    private TipoQueja tipo;
}

