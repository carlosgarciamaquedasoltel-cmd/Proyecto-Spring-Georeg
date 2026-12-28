package movimientos_service.mappers;

import movimientos_service.dto.IngresoDTO;
import movimientos_service.dto.IngresoParcialDTO;
import movimientos_service.entity.Categoria;
import movimientos_service.entity.Ingreso;

public class IngresoMapper {
    public static IngresoDTO toDTO(Ingreso ingreso){
        IngresoDTO ingresoConvertido = new IngresoDTO();

        ingresoConvertido.setNombre(ingreso.getNombre());
        ingresoConvertido.setDescripcion(ingreso.getDescripcion());
        ingresoConvertido.setCategoria(ingreso.getCategoria().getId());
        ingresoConvertido.setFecha(ingreso.getFecha());
        ingresoConvertido.setId(ingreso.getId());
        ingresoConvertido.setImporte(ingreso.getImporte());

        return ingresoConvertido;
    }

     // Convertir de DTO a entidad
    public static Ingreso toEntity(IngresoDTO dto, Categoria categoria) {

        Ingreso ingreso = new Ingreso();

        ingreso.setNombre(dto.getNombre());
        ingreso.setDescripcion(dto.getDescripcion());
        ingreso.setCategoria(categoria);
        ingreso.setFecha(dto.getFecha());
        ingreso.setImporte(dto.getImporte());

        return ingreso;
    }

    // Para el PUT: copia todos los campos
    public static void actualizarEntity(Ingreso ingreso, IngresoDTO dto, Categoria categoria) {
        ingreso.setNombre(dto.getNombre());
        ingreso.setDescripcion(dto.getDescripcion());
        ingreso.setCategoria(categoria);
        ingreso.setFecha(dto.getFecha());
        ingreso.setImporte(dto.getImporte());
    }

    // Para el PATCH: copia solo los campos que no sean null
    public static void actualizarEntityParcial(Ingreso ingreso, IngresoParcialDTO dto, Categoria categoria) {
        if (dto.getNombre() != null) ingreso.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) ingreso.setDescripcion(dto.getDescripcion());
        if (dto.getFecha() != null) ingreso.setFecha(dto.getFecha());
        if (dto.getImporte() != null) ingreso.setImporte(dto.getImporte());
        if (categoria != null) ingreso.setCategoria(categoria);
    }




}
