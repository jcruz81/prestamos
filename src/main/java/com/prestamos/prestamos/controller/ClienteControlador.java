package com.prestamos.prestamos.controller;

import com.prestamos.prestamos.Cliente;
import com.prestamos.prestamos.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
 class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Cliente> obtenerTodos() {
        return service.obtenerTodos();
    }

    @PostMapping
    public ResponseEntity<String> crearCliente(@RequestBody Cliente cliente) {
        service.crearCliente(cliente);
        return ResponseEntity.status(201).body("Cliente creado");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> actualizar(@PathVariable String id, @RequestBody Cliente cliente) {
        boolean actualizado = service.actualizarCliente(id, cliente);
        return actualizado ? ResponseEntity.ok("Cliente actualizado")
                : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable String id) {
        boolean eliminado = service.eliminarCliente(id);
        return eliminado ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}/beneficio")
    public ResponseEntity<String> beneficio(@PathVariable String id) {
        return ResponseEntity.ok(service.aplicarBeneficio(id));
    }
}

