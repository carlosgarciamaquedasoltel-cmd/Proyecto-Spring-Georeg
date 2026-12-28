package movimientos_service.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


// DTO utilizado para transferir los datos de entrada y salida de un ingreso.
// Separar el DTO de la entidad evita exponer directamente la tabla de base de datos.
public class IngresoDTO {

    // Identificador generado por la base de datos y devuelto al frontend.
    // Se recomienda no enviarlo al crear el ingreso, ya que JPA lo genera.
    private Long id;

    
    @NotBlank(message = "El nombre del ingreso es obligatorio")
    private String nombre;

    private String descripcion;

    @NotNull(message = "El importe del ingreso es obligatorio")
    @Positive(message = "El importe debe ser mayor que cero")
    private BigDecimal importe;

    @NotNull(message = "La fecha del ingreso es obligatoria")
    private LocalDate fecha;

    @NotNull(message = "La categoría es obligatoria")
    private Long idCategoria;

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

    public LocalDate getFecha(){
        return this.fecha;
    }

    public void setFecha(LocalDate fecha){
        this.fecha = fecha;
    }

    public Long getCategoria(){
        return this.idCategoria;
    }

    public void setCategoria(Long categoria){
        this.idCategoria = categoria;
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
}