package cl.day1103.notificaciones.config;

import cl.day1103.notificaciones.model.Notificacion;
import cl.day1103.notificaciones.repository.NotificacionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final NotificacionRepository notificacionRepository;

    @Override
    public void run(String... args) throws Exception {
        if (notificacionRepository.count() > 0) {
            log.info(">>> DataInitializer: La BD ya tiene datos, se omite la carga inicial");
            return;
        }

        log.info(">>> DataInitializer: BD vacía detectada, insertando notificaciones de prueba...");


        notificacionRepository.save(new Notificacion("CLIENTE_CREADO", "Sistema: Se ha registrado con éxito al cliente Juan Pérez (RUT: 12345678-9)."));
        notificacionRepository.save(new Notificacion("CLIENTE_ACTUALIZADO", "Sistema: Se actualizaron los datos de contacto del cliente Carlos Rodríguez."));
        notificacionRepository.save(new Notificacion("CLIENTE_ELIMINADO", "Sistema: Se ha removido del sistema al cliente con ID 3 por inactividad."));


        notificacionRepository.save(new Notificacion("STOCK_CRITICO", "Alerta de inventario: El producto con ID 10 alcanzó el límite mínimo en bodega."));
        notificacionRepository.save(new Notificacion("VENTA_FALLIDA", "No se pudo concretar el documento VNT-1. Motivo: STOCK INSUFICIENTE."));

        log.info(">>> DataInitializer: Carga finalizada. {} clientes insertados correctamente.", notificacionRepository.count());
    }
}
