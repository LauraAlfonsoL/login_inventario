//Define el paquete donde se encuentra la interfaz service
package com.proyectoInventarios.login.services;

// Importa la entidad Usuario
import com.proyectoInventarios.login.model.Usuario;

/**
 * Interfaz que define los servicios disponibles para la gestión de usuarios.
 * Aplica los métodos principales exigidos para la lógica del Usuario.
 * @author Laura 
 */
public interface UsuarioServices {
    
    // Método para guardar un nuevo Usuario
    Usuario newUsuario (Usuario newUsaurio);
    
    // Método para consultar los usuarios
    Iterable<Usuario> getAll();
    
    // Método para modificar un Usuario existente
    Usuario modifyUsuario(Usuario usuario);
    
    // Método para eliminar un Usuario por su ID
    boolean deleteUsuario(Long idUsaurio);
    
}
