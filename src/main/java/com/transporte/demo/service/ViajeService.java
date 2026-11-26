
package com.transporte.demo.service;

import com.transporte.demo.model.Viaje;
import com.transporte.demo.repository.ViajeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ViajeService {

    private final ViajeRepository viajeRepository;

    public ViajeService(ViajeRepository viajeRepository) {
        this.viajeRepository = viajeRepository;
    }

    public List<Viaje> listarViajes() {
        return viajeRepository.findAll();
    }

    public Optional<Viaje> buscarPorId(String id) {
        return viajeRepository.findById(id);
    }

    public Viaje guardarViaje(Viaje viaje) {
        return viajeRepository.save(viaje);
    }

    public void eliminarViaje(String id) {
        viajeRepository.deleteById(id);
    }
}
