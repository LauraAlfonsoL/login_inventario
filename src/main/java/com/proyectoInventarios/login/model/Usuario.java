package com.proyectoInventarios.login.model;

/**
 * Clase para elaborar la entidad Usuario de la aplicación
 * @author Laura
 */
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data

public class Usuario {
    @Id
    @Column
    private Long idUsuario;
    
    @Column 
    private String nombre;
    
    @Column 
    private String identificacion;
    
    @Column 
    private String email;
    
    @Column 
    private String telefono;
    
    @Column 
    private String contrasena;
    
    @Column
    private String rol;
}
