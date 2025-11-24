
package com.example.Vehiculos.Repository;

import com.example.Vehiculos.Domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UsuarioRepository  extends JpaRepository<Usuario, Long>  {
    
    User findByUsuario(String usuario);
    

}
