package movimientos_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import movimientos_service.entity.Categoria;


/*

JpaRepository recibe dos parámetros:
 1. Categoria: la entidad con la que vamos a trabajar.
 2. Long: el tipo de dato de su identificador (ID).

*/

public interface CategoriaRepository extends JpaRepository<Categoria, Long>{

    /*
     * Métodos que heredamos automáticamente de JpaRepository:
     *
     * findAll()       -> Obtiene todas las categorias.
     * findById(id)    -> Busca una categoria por su ID.
     * save(categoria)     -> Guarda o actualiza una categoria.
     * deleteById(id)  -> Elimina una categoria por su ID.
     * count()         -> Cuenta los registros existentes.
     *
     * No se necesita escribirlos ni implementarlos.
     */

}
