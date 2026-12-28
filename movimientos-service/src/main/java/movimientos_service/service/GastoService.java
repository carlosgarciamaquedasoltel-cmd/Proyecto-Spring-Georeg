package movimientos_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import movimientos_service.dto.GastoDTO;
import movimientos_service.dto.GastoParcialDTO;
import movimientos_service.entity.Categoria;
import movimientos_service.entity.Gasto;
import movimientos_service.mappers.GastoMapper;
import movimientos_service.repository.GastoRepository;

@Service
public class GastoService {

    @Autowired
    private GastoRepository gastoRepository;

    @Autowired
    private CategoriaService categoriaService;

    /* Obtener gastos */
    public Optional<GastoDTO> getGastoPorId(Long id) {
        return this.gastoRepository.findById(id).map(GastoMapper::toDTO);
    }

    public List<GastoDTO> getGastos() {
        return this.gastoRepository.findAll().stream().map(GastoMapper::toDTO).toList();
    }

    /* Crear gasto */
    public GastoDTO crearGasto(GastoDTO gastoDTO) {

        Categoria categoria = categoriaService.getCategoriaEntidadPorId(gastoDTO.getCategoria())
            .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        Gasto gasto = GastoMapper.toEntity(gastoDTO, categoria);
        Gasto gastoGuardado = gastoRepository.save(gasto);
        return GastoMapper.toDTO(gastoGuardado);
    }

    /* Actualizar gasto completo ( PUT ) */
    public Optional<GastoDTO> actualizarGastoCompleto(Long id, GastoDTO gastoActualizado) {
        Optional<Gasto> gastoBuscado = this.gastoRepository.findById(id);

        if (gastoBuscado.isEmpty()) {
            return Optional.empty();
        }

        Categoria categoria = categoriaService.getCategoriaEntidadPorId(gastoActualizado.getCategoria())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        Gasto gasto = gastoBuscado.get();
        GastoMapper.actualizarEntity(gasto, gastoActualizado, categoria);
        Gasto gastoGuardado = this.gastoRepository.save(gasto);
        return Optional.of(GastoMapper.toDTO(gastoGuardado));
    }

    /* Actualizar gasto parcialmente ( PATCH ) */
    public Optional<GastoDTO> actualizarGastoParcial(Long id, GastoParcialDTO gastoActualizado) {
        Optional<Gasto> gastoBuscado = this.gastoRepository.findById(id);

        if (gastoBuscado.isEmpty()) {
            return Optional.empty();
        }

        Gasto gasto = gastoBuscado.get();
        Categoria categoria = categoriaService.getCategoriaEntidadPorId(gastoActualizado.getCategoria())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        GastoMapper.actualizarEntityParcial(gasto, gastoActualizado, categoria);
        Gasto gastoGuardado = this.gastoRepository.save(gasto);
        return Optional.of(GastoMapper.toDTO(gastoGuardado));
    }

    /* Eliminar gasto */
    public boolean eliminarGasto(Long id) {
        Optional<Gasto> gastoBuscado = this.gastoRepository.findById(id);

        if (!gastoBuscado.isEmpty()) {
            this.gastoRepository.deleteById(id);
            return true;
        }

        return false;
    }
}
