package movimientos_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import movimientos_service.dto.IngresoDTO;
import movimientos_service.dto.IngresoParcialDTO;
import movimientos_service.entity.Categoria;
import movimientos_service.entity.Ingreso;
import movimientos_service.mappers.IngresoMapper;
import movimientos_service.repository.IngresoRepository;

/* 
    Siempre en un servicio utilizamos su propio repository unicamente. En caso de usar algo de otra entidad, usamos su servicio. 

    map() -> Transforma el contenido de un Optional.

    IngresoMapper::toDTO esto significa -> Es una referencia a un método (Method Reference).

    stream(): permite procesar la lista.
    map(): convierte cada Ingreso en un IngresoDTO.
    toList(): devuelve la lista resultante.
    */

@Service
public class IngresoService {

    @Autowired
    private IngresoRepository ingresoRepository;

    @Autowired
    private CategoriaService categoriaService;

    /* Obtener ingresos */
        public Optional<IngresoDTO> getIngresoPorId(Long id) {
            return ingresoRepository.findById(id).map(IngresoMapper::toDTO);
        }

        public List<IngresoDTO> getIngresos() {

            return ingresoRepository.findAll().stream().map(IngresoMapper::toDTO).toList();
        }

        public List<IngresoDTO> getIngresosPorCategoria(Long idCategoria) {
            return ingresoRepository.findByCategoriaId(idCategoria).stream().map(IngresoMapper::toDTO).toList();
        }

    /* Crear ingreso */
        public IngresoDTO crearIngreso(IngresoDTO ingresoDTO) {

            //Buscamos la categoría por su identificador a traves del servicio
            Categoria categoria = categoriaService.getCategoriaEntidadPorId(ingresoDTO.getCategoria())
                    .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

            Ingreso ingreso = IngresoMapper.toEntity(ingresoDTO, categoria);
            Ingreso guardado = ingresoRepository.save(ingreso);
            return IngresoMapper.toDTO(guardado);
        }


    /* Actualizar ingreso completo ( PUT )*/
        public Optional<IngresoDTO> actualizarIngresoCompleto(Long id, IngresoDTO ingresoActualizado) {
            /* primero buscamos el ingreso a actualizar */
            Optional<Ingreso> ingresoBuscado = this.ingresoRepository.findById(id);

            if (!ingresoBuscado.isEmpty()) {
                Ingreso ingreso = ingresoBuscado.get();
                Categoria categoria = categoriaService.getCategoriaEntidadPorId(ingresoActualizado.getCategoria())
                        .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

                IngresoMapper.actualizarEntity(ingreso, ingresoActualizado, categoria);
                Ingreso guardado = ingresoRepository.save(ingreso);

                return Optional.of(IngresoMapper.toDTO(guardado));
            } else {
                return Optional.empty();
            }
        }

        
    /* Actualizar ingreso parcialmente (PATCH) */
    public Optional<IngresoDTO> actualizarIngresoParcial(Long id, IngresoParcialDTO ingresoActualizado) {

        // Buscamos el ingreso por su ID
        Optional<Ingreso> ingresoBuscado = this.ingresoRepository.findById(id);

        if (!ingresoBuscado.isEmpty()) {

            Ingreso ingreso = ingresoBuscado.get();

            Categoria categoria = categoriaService.getCategoriaEntidadPorId(ingresoActualizado.getCategoria())
                        .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

            IngresoMapper.actualizarEntityParcial(ingreso, ingresoActualizado, categoria);
            Ingreso ingresoGuardado = this.ingresoRepository.save(ingreso);
            return Optional.of(IngresoMapper.toDTO(ingresoGuardado));
        }

        return Optional.empty();
    }

    /* Eliminar ingreso */
    public boolean eliminarIngreso(Long id) {
            Optional<Ingreso> ingresoBuscado = this.ingresoRepository.findById(id);
            
            if (!ingresoBuscado.isEmpty()) {
                this.ingresoRepository.deleteById(id);
                return true;
            }

            return false;
        }

}
