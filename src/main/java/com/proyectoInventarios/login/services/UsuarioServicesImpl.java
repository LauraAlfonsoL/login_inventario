package com.proyectoInventarios.login.services;

import com.proyectoInventarios.login.model.Usuario;
import com.proyectoInventarios.login.repository.UsuarioRepository;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

//Indica que esta clase es un servicio Spring
@Service
public class UsuarioServicesImpl implements UsuarioServices{
    // Inyecta el repositorio para acceder a la base de datos
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    // CREATE: Guarda un nuevo Usuario
    @Override
    public Usuario newUsuario(Usuario newUsuario){
        return usuarioRepository.save(newUsuario);
    }
    // READ: Consulta todos los aprendices
    @Override
    public Iterable<Usuario> getAll() {
        return usuarioRepository.findAll();
    }
    // UPDATE: Modifica un aprendiz existente
    @Override
    public Usuario modifyUsuario(Usuario usuario){
        // Busca el aprendiz por su ID
        Optional<Usuario> usuarioEncontrado =
                usuarioRepository.findById(usuario.getIdUsuario());
        // Si el Usuario existe actualiza sus datos
        if(usuarioEncontrado.isPresent()) {
            Usuario usuarioActual = usuarioEncontrado.get();
            usuarioActual.setNombre(usuario.getNombre());
            usuarioActual.setIdentificacion(usuario.getIdentificacion());
            usuarioActual.setEmail(usuario.getEmail());
            usuarioActual.setTelefono(usuario.getTelefono());
            usuarioActual.setContrasena(usuario.getContrasena());
            usuarioActual.setRol(usuario.getRol());
            
            // Guarda los cambios en la Base de Datos
            return usuarioRepository.save(usuarioActual);
        }
        // Si el Usuario no existe, retorna false
        return null;
    }
    // DELETE: Elimina un Usuario por ID
    @Override
    public boolean deleteUsuario(Long idUsuario) {
        
        // Busca si el Usuario existe 
        Optional<Usuario> usuarioEncontrado =
                usuarioRepository.findById(idUsuario);
        
        // Si existe, lo elimina
        if (usuarioEncontrado.isPresent()) {
            usuarioRepository.delete(usuarioEncontrado.get());
            return true;
        }
        
        // Si no existe, retorna false
        return false;
    }
}
