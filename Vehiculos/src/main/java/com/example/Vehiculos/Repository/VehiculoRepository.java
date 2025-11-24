

package com.example.Vehiculos.Repository;


import com.example.Vehiculos.Domain.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;



public interface VehiculoRepository extends JpaRepository<Vehiculo, Long>  {

}
