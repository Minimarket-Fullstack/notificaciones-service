import cl.day1103.notificaciones.dto.NotificacionRequestDTO;
import cl.day1103.notificaciones.dto.NotificacionResponseDTO;
import cl.day1103.notificaciones.model.Notificacion;
import cl.day1103.notificaciones.repository.NotificacionRepository;
import cl.day1103.notificaciones.service.NotificacionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificacionServiceMockitoTest {

    @Mock
    private NotificacionRepository notificacionRepository;

    @InjectMocks
    private NotificacionService notificacionService;

    @Test
    void crearNotificacion_deberiaGuardarNotificacion() {
        NotificacionRequestDTO dto = new NotificacionRequestDTO("STOCK_CRITICO", "Stock bajo");
        Notificacion guardada = new Notificacion(1L, "STOCK_CRITICO", "Stock bajo", null, false);
        when(notificacionRepository.save(any(Notificacion.class))).thenReturn(guardada);

        NotificacionResponseDTO resultado = notificacionService.crearNotificacion(dto);

        assertEquals(1L, resultado.getId());
        assertEquals("STOCK_CRITICO", resultado.getTipo());
        verify(notificacionRepository).save(any(Notificacion.class));
    }

    @Test
    void obtenerTodas_deberiaRetornarLista() {
        Notificacion notificacion = new Notificacion(1L, "VENTA_FALLIDA", "Error venta", null, false);
        when(notificacionRepository.findAll()).thenReturn(List.of(notificacion));

        List<NotificacionResponseDTO> resultado = notificacionService.obtenerTodas();

        assertEquals(1, resultado.size());
        assertEquals("VENTA_FALLIDA", resultado.get(0).getTipo());
        verify(notificacionRepository).findAll();
    }

    @Test
    void obtenerPorId_deberiaRetornarNotificacion() {
        Notificacion notificacion = new Notificacion(1L, "INFO", "Mensaje", null, false);
        when(notificacionRepository.findById(1L)).thenReturn(Optional.of(notificacion));

        NotificacionResponseDTO resultado = notificacionService.obtenerPorId(1L);

        assertEquals(1L, resultado.getId());
        verify(notificacionRepository).findById(1L);
    }

@Test
    void obtenerPorId_deberiaLanzarExcepcionSiNoExiste() {
        when(notificacionRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> notificacionService.obtenerPorId(99L));
        verify(notificacionRepository).findById(99L);
    }

    @Test
    void obtenerTodas_deberiaRetornarListaVacia() {
        when(notificacionRepository.findAll()).thenReturn(List.of());

        List<NotificacionResponseDTO> resultado = notificacionService.obtenerTodas();

        assertTrue(resultado.isEmpty());
        verify(notificacionRepository).findAll();
    }
}
