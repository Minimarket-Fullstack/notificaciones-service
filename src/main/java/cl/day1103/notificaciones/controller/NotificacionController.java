package cl.day1103.notificaciones.controller;

import cl.day1103.notificaciones.dto.NotificacionRequestDTO;
import cl.day1103.notificaciones.dto.NotificacionResponseDTO;
import cl.day1103.notificaciones.service.NotificacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Notificaciones",
        description = "Operaciones relacionadas con notificaciones del sistema"
)
@RestController
@RequestMapping({"/api/v1/notificaciones", "/api/notificaciones"})
@RequiredArgsConstructor
@Slf4j
public class NotificacionController {

    private final NotificacionService notificacionService;

    @Operation(summary = "Crear una nueva notificación")
    @PostMapping
    public ResponseEntity<NotificacionResponseDTO> recibirAlerta(
            @Valid @RequestBody NotificacionRequestDTO dto) {

        log.info("[NOTIFICACIÓN CONTROLLER] Petición POST recibida");

        NotificacionResponseDTO respuesta =
                notificacionService.crearNotificacion(dto);

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @Operation(summary = "Listar todas las notificaciones")
    @GetMapping
    public ResponseEntity<List<NotificacionResponseDTO>> listarNotificaciones() {

        log.info("[NOTIFICACIÓN CONTROLLER] Petición GET recibida");

        List<NotificacionResponseDTO> lista =
                notificacionService.obtenerTodas();

        return ResponseEntity.ok(lista);
    }
}