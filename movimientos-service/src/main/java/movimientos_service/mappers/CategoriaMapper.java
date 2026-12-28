package movimientos_service.mappers;

import movimientos_service.dto.CategoriaDTO;
import movimientos_service.entity.Categoria;

public class CategoriaMapper {

    public static CategoriaDTO toDTO(Categoria categoria) {
        CategoriaDTO dto = new CategoriaDTO();
        dto.setId(categoria.getId());
        dto.setNombre(categoria.getNombre());
        dto.setTipoCategoria(categoria.getTipoCategoria());
        return dto;
    }

    public static Categoria toEntity(CategoriaDTO dto) {
        Categoria categoria = new Categoria();
        actualizarEntity(categoria, dto);
        return categoria;
    }

    public static void actualizarEntity(Categoria categoria, CategoriaDTO dto) {
        categoria.setNombre(dto.getNombre());
        categoria.setTipoCategoria(dto.getTipoCategoria());
    }
}
