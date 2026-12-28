package movimientos_service.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import movimientos_service.dto.GastoDTO;
import movimientos_service.dto.GastoParcialDTO;
import movimientos_service.service.GastoService;

@RestController
@RequestMapping("/movimientos/gastos")
public class GastoController {

    @Autowired
    private GastoService gastoService;

    /* Metodos GET */
    @GetMapping
    public List<GastoDTO> getGastos() {
        return this.gastoService.getGastos();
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
    public ResponseEntity<GastoDTO> getGasto(@PathVariable Long id) {
        Optional<GastoDTO> gastoBuscado = this.gastoService.getGastoPorId(id);

        if (gastoBuscado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(gastoBuscado.get());
    }

    /* Metodos POST */
    @PostMapping
    public ResponseEntity<GastoDTO> crearGasto(@Valid @RequestBody GastoDTO gasto) {
        GastoDTO gastoGuardado = this.gastoService.crearGasto(gasto);

        return ResponseEntity.status(HttpStatus.CREATED).body(gastoGuardado);
    }

    /* Metodos PUT */
    @PutMapping("/{id}")
    public ResponseEntity<GastoDTO> actualizarGastoCompleto(@PathVariable Long id, @Valid @RequestBody GastoDTO gasto) {
        Optional<GastoDTO> gastoActualizado = this.gastoService.actualizarGastoCompleto(id, gasto);

        if (gastoActualizado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(gastoActualizado.get());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<GastoDTO> actualizarGastoParcial(@PathVariable Long id, @RequestBody GastoParcialDTO gasto) {
        Optional<GastoDTO> gastoActualizado = this.gastoService.actualizarGastoParcial(id, gasto);

        if (gastoActualizado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(gastoActualizado.get());
    }

    /* Metodos delete */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarGasto(@PathVariable Long id) {
        boolean haEliminado = this.gastoService.eliminarGasto(id);

        if (!haEliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
