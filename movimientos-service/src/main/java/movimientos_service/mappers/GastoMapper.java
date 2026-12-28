package movimientos_service.mappers;

import movimientos_service.dto.GastoDTO;
import movimientos_service.dto.GastoParcialDTO;
import movimientos_service.entity.Categoria;
import movimientos_service.entity.Gasto;

public class GastoMapper {

    public static GastoDTO toDTO(Gasto gasto) {
        GastoDTO dto = new GastoDTO();
        dto.setId(gasto.getId());
        dto.setNombre(gasto.getNombre());
        dto.setDescripcion(gasto.getDescripcion());
        dto.setFecha(gasto.getFecha());
        dto.setImporte(gasto.getImporte());
        dto.setCategoria(gasto.getCategoria().getId());
        return dto;
    }

    public static Gasto toEntity(GastoDTO dto, Categoria categoria) {
        Gasto gasto = new Gasto();
        actualizarEntity(gasto, dto, categoria);
        return gasto;
    }

    public static void actualizarEntity(Gasto gasto, GastoDTO dto, Categoria categoria) {
        gasto.setNombre(dto.getNombre());
        gasto.setDescripcion(dto.getDescripcion());
        gasto.setFecha(dto.getFecha());
        gasto.setImporte(dto.getImporte());
        gasto.setCategoria(categoria);
    }

    public static void actualizarEntityParcial(Gasto gasto, GastoParcialDTO dto, Categoria categoria) {
        if (dto.getNombre() != null) gasto.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) gasto.setDescripcion(dto.getDescripcion());
        if (dto.getFecha() != null) gasto.setFecha(dto.getFecha());
        if (dto.getImporte() != null) gasto.setImporte(dto.getImporte());
        if (categoria != null) gasto.setCategoria(categoria);
    }
}
