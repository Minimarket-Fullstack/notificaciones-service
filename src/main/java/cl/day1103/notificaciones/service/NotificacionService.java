package cl.day1103.notificaciones.service;

import cl.day1103.notificaciones.dto.NotificacionRequestDTO;
import cl.day1103.notificaciones.dto.NotificacionResponseDTO;
import cl.day1103.notificaciones.model.Notificacion;
import cl.day1103.notificaciones.repository.NotificacionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificacionService {

    private final NotificacionRepository notificacionRepository;

    @Transactional
    public NotificacionResponseDTO crearNotificacion(NotificacionRequestDTO dto) {
        log.info("[NOTIFICACIÓN SERVICE] Procesando registro de alerta tipo: {}", dto.getTipo());

        Notificacion notificacion = new Notificacion(dto.getTipo(), dto.getMensaje());
        Notificacion guardada = notificacionRepository.save(notificacion);

        log.info("[NOTIFICACIÓN GUARDADA] Registro exitoso en Base de Datos. ID asignado: {}", guardada.getId());
        return mapearADto(guardada);
    }

    @Transactional(readOnly = true)
    public List<NotificacionResponseDTO> obtenerTodas() {
        log.info("[NOTIFICACIÓN SERVICE] Solicitando historial completo de alertas");
        return notificacionRepository.findAll().stream()
                .map(this::mapearADto)
                .collect(Collectors.toList());
    }


    @Transactional(readOnly = true)
    public NotificacionResponseDTO obtenerPorId(Long id) {
        log.info("[NOTIFICACIÓN SERVICE] Buscando notificación con ID: {}", id);
        Notificacion notificacion = notificacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificación no encontrada con ID: " + id));
        return mapearADto(notificacion);
    }

    private NotificacionResponseDTO mapearADto(Notificacion n) {
        return new NotificacionResponseDTO(
                n.getId(),
                n.getTipo(),
                n.getMensaje(),
                n.getFechaCreacion(),
                n.isLeido()
        );
    }
}