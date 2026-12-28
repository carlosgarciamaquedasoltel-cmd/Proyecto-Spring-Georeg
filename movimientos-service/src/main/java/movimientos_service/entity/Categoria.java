package movimientos_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import movimientos_service.enums.Tipo;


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
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "El nombre de la categoría es obligatorio")
    @Column(nullable = false)
    private String nombre;

    @NotNull(message = "El tipo de categoría es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Tipo tipoCategoria;
}
