package movimientos_service.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import movimientos_service.entity.Gasto;

/*

JpaRepository recibe dos parámetros:
 1. Gastos: la entidad con la que vamos a trabajar.
 2. Long: el tipo de dato de su identificador (ID).

*/
public interface GastoRepository extends JpaRepository<Gasto, Long>{

}
