package cl.day1103.notificaciones.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Datos necesarios para crear una notificación")
public class NotificacionRequestDTO {

    @Schema(
            description = "Tipo de notificación",
            example = "STOCK_BAJO"
    )
    @NotBlank(message = "El tipo de notificación no puede estar vacío")
    private String tipo;

    @Schema(
            description = "Mensaje de la notificación",
            example = "El producto Coca Cola tiene stock bajo"
    )
    @NotBlank(message = "El mensaje no puede estar vacío")
    private String mensaje;
}