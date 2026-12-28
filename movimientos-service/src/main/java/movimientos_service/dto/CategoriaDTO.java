package movimientos_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import movimientos_service.enums.Tipo;

public class CategoriaDTO {

    private Long id;

    @NotBlank(message = "El nombre de la categoría es obligatorio")
    private String nombre;

    @NotNull(message = "El tipo de categoría es obligatorio")
    private Tipo tipoCategoria;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Tipo getTipoCategoria() {
        return tipoCategoria;
    }

    public void setTipoCategoria(Tipo tipoCategoria) {
        this.tipoCategoria = tipoCategoria;
    }
}
