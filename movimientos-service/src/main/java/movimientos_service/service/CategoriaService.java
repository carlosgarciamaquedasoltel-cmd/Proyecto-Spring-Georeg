package movimientos_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import movimientos_service.dto.CategoriaDTO;
import movimientos_service.entity.Categoria;
import movimientos_service.mappers.CategoriaMapper;
import movimientos_service.repository.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    /* Obtener categorias */
    public Optional<CategoriaDTO> getCategoriaPorId(Long id) {
        return this.categoriaRepository.findById(id).map(CategoriaMapper::toDTO);
    }

    public Optional<Categoria> getCategoriaEntidadPorId(Long id) {
        return this.categoriaRepository.findById(id);
    }

    public List<CategoriaDTO> getCategorias() {
        return this.categoriaRepository.findAll().stream().map(CategoriaMapper::toDTO).toList();
    }

    /* Crear categoria */
    public CategoriaDTO crearCategoria(CategoriaDTO categoriaDTO) {
        Categoria categoria = CategoriaMapper.toEntity(categoriaDTO);
        Categoria categoriaGuardada = this.categoriaRepository.save(categoria);
        return CategoriaMapper.toDTO(categoriaGuardada);
    }

    /* Actualizar categoria completa ( PUT ) */
    public Optional<CategoriaDTO> actualizarCategoriaCompleta(Long id, CategoriaDTO categoriaActualizada) {
        Optional<Categoria> categoriaBuscada = this.categoriaRepository.findById(id);

        if (categoriaBuscada.isPresent()) {
            Categoria categoria = categoriaBuscada.get();
            CategoriaMapper.actualizarEntity(categoria, categoriaActualizada);
            Categoria categoriaGuardada = this.categoriaRepository.save(categoria);
            return Optional.of(CategoriaMapper.toDTO(categoriaGuardada));
        }

        return Optional.empty();
    }

    /* Eliminar categoria */
    public boolean eliminarCategoria(Long id) {
        Optional<Categoria> categoriaBuscada = this.categoriaRepository.findById(id);

        if (!categoriaBuscada.isEmpty()) {
            this.categoriaRepository.deleteById(id);
            return true;
        }

        return false;
    }
}
