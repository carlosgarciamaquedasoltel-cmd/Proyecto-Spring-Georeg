
package movimientos_service.dto;

import java.math.BigDecimal;
import java.time.LocalDate;


public class GastoParcialDTO {

    private String nombre;

    private String descripcion;

    private BigDecimal importe;

    private LocalDate fecha;

    private Long idCategoria;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public void setImporte(BigDecimal importe) {
        this.importe = importe;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Long getCategoria() {
        return idCategoria;
    }

    public void setCategoria(Long categoria) {
        this.idCategoria = categoria;
    }
}
