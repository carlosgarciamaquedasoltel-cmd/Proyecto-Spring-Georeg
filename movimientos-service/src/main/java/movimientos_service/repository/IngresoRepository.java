package movimientos_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import movimientos_service.entity.Ingreso;

/*

JpaRepository recibe dos parámetros:
 1. Ingresos: la entidad con la que vamos a trabajar.
 2. Long: el tipo de dato de su identificador (ID).

*/
public interface IngresoRepository extends JpaRepository<Ingreso, Long>{
    
    List<Ingreso> findByCategoriaId(Long idCategoria);
}
