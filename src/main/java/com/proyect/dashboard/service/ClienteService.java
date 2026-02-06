package com.proyect.dashboard.service;

import com.proyect.dashboard.model.Cliente;
import com.proyect.dashboard.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // Obtener todos los clientes
    public List<Cliente> obtenerTodos() {
        return clienteRepository.findByEstadoRegistro("A");
    }

    // Guardar un nuevo cliente
    public Cliente guardarCliente(Cliente cliente) {
        cliente.setEstadoRegistro("A");
        return clienteRepository.save(cliente);
    }

    // Buscar por ID
    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    // Eliminar cliente
    public void eliminarCliente(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        // En lugar de borrar, cambiamos el estado a "I"
        cliente.setEstadoRegistro("I");

        // Guardamos el cambio
        clienteRepository.save(cliente);
    }

    // Actualizar cliente
    public Cliente actualizarCliente(Long id, Cliente clienteActualizado) {
        return clienteRepository.findById(id).map(clienteExistente -> {
            // Actualizamos solo los campos necesarios
            clienteExistente.setNombre(clienteActualizado.getNombre());
            clienteExistente.setDireccion(clienteActualizado.getDireccion());
            clienteExistente.setTelefono(clienteActualizado.getTelefono());

            // Guardamos los cambios
            return clienteRepository.save(clienteExistente);
        }).orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));
    }
}