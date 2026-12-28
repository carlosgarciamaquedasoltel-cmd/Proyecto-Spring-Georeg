package movimientos_service.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*  
    @Data: Decorador de lombok --> Crea los getters, setters, toString y hashCode 
    @AllArgsConstructor: Decorador de lombok --> Genera un constructor que recibe como parametros todos los atributos 
    @NoArgsConstructor: Decorador de lombok  -->Genera un constructor vacio, es decir, sin parametros

    Tipo de relacion:
    @ManyToOne
    @OneToMany
    @ManyToMany
    @OneToOne

     * LAZY: No carga la categoría hasta que la necesitas.
     * EAGER: Carga la categoría automáticamente al consultar el gasto.
    
*/

@Entity
@Data
@AllArgsConstructor 
@NoArgsConstructor 
public class Ingreso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del ingreso es obligatorio")
    @Column(nullable = false)
    private String nombre;

    private String descripcion;

    @NotNull(message = "El importe del ingreso es obligatorio")
    @Positive(message = "El importe debe ser mayor que cero")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal importe;

    @NotNull(message = "La fecha del ingreso es obligatoria")
    @Column(nullable = false)
    private LocalDate fecha;

    @NotNull(message = "La categoría es obligatoria")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;
}

