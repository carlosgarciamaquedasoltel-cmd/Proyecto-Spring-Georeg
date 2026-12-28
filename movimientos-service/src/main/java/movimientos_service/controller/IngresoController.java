package movimientos_service.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import movimientos_service.dto.IngresoDTO;
import movimientos_service.dto.IngresoParcialDTO;
import movimientos_service.service.IngresoService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/movimientos/ingresos")
public class IngresoController {

    @Autowired
    private IngresoService ingresoService;

    /* Metodos GET */
    @GetMapping
    // Devuelve entidades en este GET; no usa IngresoDTO.
    public List<IngresoDTO> getIngresos() {
        return this.ingresoService.getIngresos();
    }

    /*
     * Response entity nos permite controlar la respuesta HTTP ( 200, 400, 404...)
    Método	        ResponseEntity	             Código HTTP
    GET	                ok()	                    200
    POST	     status(HttpStatus.CREATED)	        201
    PUT	                ok()	                    200
    DELETE	         noContent()	                204
    Cualquier operación	notFound()	                404
     */
    @GetMapping("/{id}")
    public ResponseEntity<IngresoDTO> getIngreso(@PathVariable Long id) {
        Optional<IngresoDTO> ingresoBuscado = this.ingresoService.getIngresoPorId(id);

        if (ingresoBuscado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ingresoBuscado.get());
    }


    @GetMapping("/obtenerPorCategoria/{categoria}")
    public ResponseEntity<List<IngresoDTO>> getIngresoPorCategoria(@PathVariable Long categeoriaId) {
        List<IngresoDTO> ingresosBuscados = ingresoService.getIngresosPorCategoria(categeoriaId);

        if(ingresosBuscados.isEmpty()){
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(ingresosBuscados);
    }
    
    /* Métodos POST */
    @PostMapping
    public ResponseEntity<IngresoDTO> crearIngreso(@Valid @RequestBody IngresoDTO ingresoDTO) {
        IngresoDTO ingresoGuardado =this.ingresoService.crearIngreso(ingresoDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(ingresoGuardado);
    }
    
    /* Metodos PUT */
    @PatchMapping("/{id}")
    public ResponseEntity<IngresoDTO> actualizarIngresoCompleto(@PathVariable Long id, @RequestBody IngresoDTO ingreso) {
        Optional<IngresoDTO> ingresoActualizado = this.ingresoService.actualizarIngresoCompleto(id, ingreso);

        if(ingresoActualizado.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(ingresoActualizado.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<IngresoDTO> actualizarIngresoParcial(@PathVariable Long id, @RequestBody IngresoParcialDTO ingreso) {
        Optional<IngresoDTO> ingresoActualizado = this.ingresoService.actualizarIngresoParcial(id, ingreso);

        if(ingresoActualizado.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(ingresoActualizado.get());
    }

    /* Metodos delete */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarIngreso(@PathVariable Long id) {
        boolean haEliminado = this.ingresoService.eliminarIngreso(id);

        if(!haEliminado){
            return ResponseEntity.notFound().build();
        }

         return ResponseEntity.noContent().build();     
    }

}
