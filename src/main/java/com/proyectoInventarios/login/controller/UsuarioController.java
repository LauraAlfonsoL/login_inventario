package com.proyectoInventarios.login.controller;

import com.proyectoInventarios.login.model.Usuario;
import com.proyectoInventarios.login.services.UsuarioServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// Indica que esta clase es un Controlador de Tipo API REST 
@RestController

@RequestMapping("/Usuario")
public class UsuarioController {
    
    // Implementa el servicio sin usar la palabra 'new'
    @Autowired
    private UsuarioServices usuarioServices;
    
    // Endpoint para guardar un nuevo Usuario en el sistema
    @PostMapping("/nuevo")
    public Usuario newUsuario(@RequestBody Usuario usuario){
        return usuarioServices.newUsuario(usuario);
    }
    
    // Endpoint para consultar y listar todos los usuarios registrados
    @GetMapping("/mostar")
    public Iterable<Usuario> getAll() {
        return usuarioServices.getAll();
    }
    
    // Endpoint para modificar o actualizar los datos de un Usuario existente    
    @PostMapping("/modificar")
    public Usuario updateUsuario(@RequestBody Usuario usuario) {
        return usuarioServices.modifyUsuario(usuario);
    }
    
    // Endpoint para eliminar un usuario del sistema mediante su ID
    @DeleteMapping("/eliminar/{id}")
    public boolean deleteUsuario(@PathVariable("id") long idUsuario){
        return usuarioServices.deleteUsuario(idUsuario);
    }
}

