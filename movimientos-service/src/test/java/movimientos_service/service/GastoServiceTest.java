package movimientos_service.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import movimientos_service.dto.GastoDTO;
import movimientos_service.dto.GastoParcialDTO;
import movimientos_service.entity.Categoria;
import movimientos_service.entity.Gasto;
import movimientos_service.enums.Tipo;
import movimientos_service.repository.GastoRepository;

@ExtendWith(MockitoExtension.class)
class GastoServiceTest {

    @Mock
    private GastoRepository gastoRepository;

    @Mock
    private CategoriaService categoriaService;

    @InjectMocks
    private GastoService gastoService;

    @Test
    void actualizarGastoParcialConservaCamposNoEnviadosYCategoria() {
        Categoria categoria = new Categoria(2L, "Hogar", Tipo.FIJO);
        Gasto existente = new Gasto(1L, "Alquiler", "Mensual", new BigDecimal("800.00"),
                LocalDate.of(2026, 1, 1), categoria);
        when(gastoRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(gastoRepository.save(any(Gasto.class))).thenAnswer(invocacion -> invocacion.getArgument(0));

        GastoParcialDTO cambios = new GastoParcialDTO();
        cambios.setNombre("Alquiler actualizado");

        Optional<GastoDTO> respuesta = gastoService.actualizarGastoParcial(1L, cambios);

        assertTrue(respuesta.isPresent());
        assertEquals("Alquiler actualizado", respuesta.get().getNombre());
        assertEquals("Mensual", respuesta.get().getDescripcion());
        assertEquals(new BigDecimal("800.00"), respuesta.get().getImporte());
        assertEquals(2L, respuesta.get().getCategoria());
        verifyNoInteractions(categoriaService);
    }
}
