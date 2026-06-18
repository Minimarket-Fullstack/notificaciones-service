package cl.day1103.notificaciones.assembler;

import cl.day1103.notificaciones.controller.NotificacionControllerV2;
import cl.day1103.notificaciones.dto.NotificacionResponseDTO;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class NotificacionModelAssembler implements RepresentationModelAssembler<NotificacionResponseDTO, EntityModel<NotificacionResponseDTO>> {

    @Override
    public EntityModel<NotificacionResponseDTO> toModel(NotificacionResponseDTO notificacion) {
        return EntityModel.of(notificacion,
                linkTo(methodOn(NotificacionControllerV2.class).obtenerPorId(notificacion.getId())).withSelfRel(),
                linkTo(methodOn(NotificacionControllerV2.class).listarNotificaciones()).withRel("notificaciones"));
    }
}
