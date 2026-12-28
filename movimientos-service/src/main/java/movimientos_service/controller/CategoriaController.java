package movimientos_service.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import movimientos_service.dto.CategoriaDTO;
import movimientos_service.service.CategoriaService;

@RestController
@RequestMapping("/movimientos/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    /* Metodos GET */
    @GetMapping
    public List<CategoriaDTO> getCategorias() {
        return this.categoriaService.getCategorias();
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
    public ResponseEntity<CategoriaDTO> getCategoria(@PathVariable Long id) {
        Optional<CategoriaDTO> categoriaBuscada = this.categoriaService.getCategoriaPorId(id);

        if (categoriaBuscada.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(categoriaBuscada.get());
    }

    /* Metodos POST */
    @PostMapping
    public ResponseEntity<CategoriaDTO> crearCategoria(@Valid @RequestBody CategoriaDTO categoria) {
        CategoriaDTO categoriaGuardada = this.categoriaService.crearCategoria(categoria);

        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaGuardada);
    }

    /* Metodos PUT */
    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> actualizarCategoriaCompleta(@PathVariable Long id, @Valid @RequestBody CategoriaDTO categoria) {
        Optional<CategoriaDTO> categoriaActualizada = this.categoriaService.actualizarCategoriaCompleta(id, categoria);

        if (categoriaActualizada.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(categoriaActualizada.get());
    }

    /* Metodos delete */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Long id) {
        boolean haEliminado = this.categoriaService.eliminarCategoria(id);

        if (!haEliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
