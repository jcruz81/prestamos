import com.prestamos.prestamos.*;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.logging.Logger;

import static com.prestamos.prestamos.TipoCliente.REGULAR;
import static com.prestamos.prestamos.TipoCliente.VIP;

@Service
class PrestamoService {

    private final PrestamoRepository prestamoRepo;
    private final ClienteRepository clienteRepo;
    private static final Logger logger = Logger.getLogger(PrestamoService.class.getName());

    public PrestamoService(PrestamoRepository prestamoRepo, ClienteRepository clienteRepo) {
        this.prestamoRepo = prestamoRepo;
        this.clienteRepo = clienteRepo;
    }

    public void crearPrestamo(Prestamo prestamo) {
        prestamoRepo.save(prestamo);
        logger.info("Préstamo creado: " + prestamo);
    }

    public List<Prestamo> obtenerPrestamosActivos() {
        logger.info("Obteniendo préstamos pendientes");
        return prestamoRepo.findByEstado(EstadoPrestamo.PENDIENTE);
    }

    public boolean actualizarEstado(String id, EstadoPrestamo nuevoEstado) {
        Optional<Prestamo> opt = prestamoRepo.findById(id);
        if (opt.isPresent()) {
            Prestamo p = opt.get();
            p.setEstado(nuevoEstado);
            prestamoRepo.save(p);
            logger.info("Estado actualizado para préstamo: " + id);
            return true;
        }
        logger.warning("Préstamo no encontrado: " + id);
        return false;
    }

    public boolean eliminarPrestamo(String id) {
        if (prestamoRepo.existsById(id)) {
            prestamoRepo.deleteById(id);
            logger.info("Préstamo eliminado: " + id);
            return true;
        }
        logger.warning("Préstamo no encontrado para eliminar: " + id);
        return false;
    }

    public double calcularTotalAPagar(String prestamoId) {
        Prestamo p = prestamoRepo.findById(prestamoId).orElseThrow();
        Cliente c = clienteRepo.findById(p.getClienteId()).orElseThrow();

        double tasa = switch (c.getTipoCliente()) {
            case VIP -> 0.05;
            case REGULAR -> 0.10;
        };

        double total = p.getMonto() * (1 + tasa);
        logger.info("Total a pagar para préstamo " + prestamoId + ": " + total);
        return total;
    }
}
