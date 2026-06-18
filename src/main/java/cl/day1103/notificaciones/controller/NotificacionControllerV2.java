package cl.day1103.notificaciones.controller;

import cl.day1103.notificaciones.assembler.NotificacionModelAssembler;
import cl.day1103.notificaciones.dto.NotificacionRequestDTO;
import cl.day1103.notificaciones.dto.NotificacionResponseDTO;
import cl.day1103.notificaciones.service.NotificacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Tag(
        name = "Notificaciones V2 - HATEOAS",
        description = "Operaciones de notificaciones con enlaces HATEOAS"
)
@RestController
@RequestMapping("/api/v2/notificaciones")
@RequiredArgsConstructor
@Slf4j
public class NotificacionControllerV2 {

    private final NotificacionService notificacionService;
    private final NotificacionModelAssembler assembler;

    @Operation(summary = "Crear una nueva notificación con respuesta HATEOAS")
    @PostMapping
    public ResponseEntity<EntityModel<NotificacionResponseDTO>> recibirAlerta(
            @Valid @RequestBody NotificacionRequestDTO dto) {

        log.info("[NOTIFICACIÓN CONTROLLER V2] Petición POST recibida");
        NotificacionResponseDTO respuesta = notificacionService.crearNotificacion(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(assembler.toModel(respuesta));
    }

    @Operation(summary = "Listar todas las notificaciones con HATEOAS")
    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<NotificacionResponseDTO>>> listarNotificaciones() {

        log.info("[NOTIFICACIÓN CONTROLLER V2] Petición GET recibida");

        List<EntityModel<NotificacionResponseDTO>> lista = notificacionService.obtenerTodas()
                .stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        CollectionModel<EntityModel<NotificacionResponseDTO>> respuesta = CollectionModel.of(lista,
                linkTo(methodOn(NotificacionControllerV2.class).listarNotificaciones()).withSelfRel());

        return ResponseEntity.ok(respuesta);
    }

    @Operation(summary = "Buscar notificación por ID con HATEOAS")
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<NotificacionResponseDTO>> obtenerPorId(@PathVariable Long id) {
        NotificacionResponseDTO notificacion = notificacionService.obtenerPorId(id);
        return ResponseEntity.ok(assembler.toModel(notificacion));
    }
}
