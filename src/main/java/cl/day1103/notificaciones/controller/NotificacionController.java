package cl.day1103.notificaciones.controller;

import cl.day1103.notificaciones.dto.NotificacionRequestDTO;
import cl.day1103.notificaciones.dto.NotificacionResponseDTO;
import cl.day1103.notificaciones.model.Notificacion;
import cl.day1103.notificaciones.service.NotificacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
@RequiredArgsConstructor
@Slf4j
public class NotificacionController {

    private final NotificacionService notificacionService;

    @PostMapping
    public ResponseEntity<NotificacionResponseDTO> recibirAlerta(@Valid @RequestBody NotificacionRequestDTO dto) {
        log.info("[NOTIFICACIÓN CONTROLLER] Petición POST recibida en /api/notificaciones");
        NotificacionResponseDTO respuesta = notificacionService.crearNotificacion(dto);
        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<NotificacionResponseDTO>> listarNotificaciones() {
        log.info("[NOTIFICACIÓN CONTROLLER] Petición GET recibida en /api/notificaciones");
        List<NotificacionResponseDTO> lista = notificacionService.obtenerTodas();
        return ResponseEntity.ok(lista);
    }
}
