package com.proyectoInventarios.login.repository;

// @author Laura

// Importar la entidad Usuario para trabajar con ella en la BD
import com.proyectoInventarios.login.model.Usuario;

// Importar JpaRepository de Spring Data JPA
// Para acceder a método CRUD automáticos
import org.springframework.data.jpa.repository.JpaRepository;

// Se define una entidad UsuarioRepository
// que hereda de JpaRepository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
}
