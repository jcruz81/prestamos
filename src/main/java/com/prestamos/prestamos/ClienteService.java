package com.prestamos.prestamos;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

@Service
public class ClienteService {

    private final ClienteRepository repository;
    private static final Logger logger = Logger.getLogger(ClienteService.class.getName());

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> obtenerTodos() {
        logger.info("Obteniendo todos los clientes");
        return repository.findAll();
    }

    public void crearCliente(Cliente cliente) {
        repository.save(cliente);
        logger.info("Cliente creado: " + cliente);
    }

    public boolean actualizarCliente(String id, Cliente nuevo) {
        if (repository.existsById(id)) {
            repository.save(nuevo);
            logger.info("Cliente actualizado: " + nuevo);
            return true;
        }
        logger.warning("Cliente no encontrado para actualizar: " + id);
        return false;
    }

    public boolean eliminarCliente(String id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            logger.info("Cliente eliminado: " + id);
            return true;
        }
        logger.warning("Cliente no encontrado para eliminar: " + id);
        return false;
    }

    public String aplicarBeneficio(String id) {
        Optional<Cliente> clienteOpt = repository.findById(id);
        return clienteOpt.map(c -> switch (c.getTipoCliente()) {
            case VIP -> "Cliente VIP: aplica descuento en préstamos.";
            case REGULAR -> "Cliente REGULAR: sin beneficios especiales.";
        }).orElse("Cliente no encontrado.");
    }
}
