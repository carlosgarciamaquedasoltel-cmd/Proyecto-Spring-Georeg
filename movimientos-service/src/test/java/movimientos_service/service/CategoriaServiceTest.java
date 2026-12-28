package movimientos_service.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import movimientos_service.dto.CategoriaDTO;
import movimientos_service.dto.CategoriaParcialDTO;
import movimientos_service.entity.Categoria;
import movimientos_service.enums.Tipo;
import movimientos_service.repository.CategoriaRepository;

@ExtendWith(MockitoExtension.class)
class CategoriaServiceTest {

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private CategoriaService categoriaService;

    @Test
    void crearCategoriaDevuelveCategoriaDTO() {
        when(categoriaRepository.save(any(Categoria.class))).thenAnswer(invocacion -> {
            Categoria categoria = invocacion.getArgument(0);
            categoria.setId(1L);
            return categoria;
        });

        CategoriaDTO entrada = new CategoriaDTO();
        entrada.setNombre("Hogar");
        entrada.setTipoCategoria(Tipo.FIJO);

        CategoriaDTO respuesta = categoriaService.crearCategoria(entrada);

        assertEquals(1L, respuesta.getId());
        assertEquals("Hogar", respuesta.getNombre());
        assertEquals(Tipo.FIJO, respuesta.getTipoCategoria());
    }

    @Test
    void getCategoriasDevuelveDTOs() {
        Categoria categoria = new Categoria(1L, "Hogar", Tipo.FIJO);
        when(categoriaRepository.findAll()).thenReturn(List.of(categoria));

        List<CategoriaDTO> respuesta = categoriaService.getCategorias();

        assertEquals(1, respuesta.size());
        assertEquals(1L, respuesta.get(0).getId());
        assertEquals("Hogar", respuesta.get(0).getNombre());
        assertEquals(Tipo.FIJO, respuesta.get(0).getTipoCategoria());
    }
}
