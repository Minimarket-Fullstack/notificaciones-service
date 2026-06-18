package cl.day1103.notificaciones.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respuesta de una notificación")
public class NotificacionResponseDTO {

    @Schema(description = "ID de la notificación", example = "1")
    private Long id;

    @Schema(description = "Tipo de notificación", example = "STOCK_BAJO")
    private String tipo;

    @Schema(description = "Mensaje de la notificación")
    private String mensaje;

    @Schema(description = "Fecha de creación")
    private LocalDateTime fechaCreacion;

    @Schema(description = "Indica si la notificación fue leída")
    private boolean leido;
}
