package com.saborgourmet.practicas.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.saborgourmet.practicas.model.Empresa;
import com.saborgourmet.practicas.repository.EmpresaRepository;
import com.saborgourmet.practicas.repository.PracticaProfesionalRepository;

/**
 * Gestiona las operaciones de empresas colaboradoras.
 */
@Service
@Transactional
public class EmpresaService {

    private final EmpresaRepository empresaRepository;
    private final PracticaProfesionalRepository practicaRepository;

    public EmpresaService(
            EmpresaRepository empresaRepository,
            PracticaProfesionalRepository practicaRepository) {
        this.empresaRepository = empresaRepository;
        this.practicaRepository = practicaRepository;
    }

    public Empresa guardar(Empresa empresa) {
        if (empresaRepository.existsByNombreIgnoreCase(empresa.getNombre())) {
            throw new IllegalArgumentException(
                    "La empresa ya se encuentra registrada.");
        }

        return empresaRepository.save(empresa);
    }

    @Transactional(readOnly = true)
    public List<Empresa> listarTodas() {
        return empresaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Empresa buscarPorId(Long id) {
        return empresaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró la empresa con ID: " + id));
    }

    public Empresa actualizar(Long id, Empresa datos) {
        Empresa empresa = buscarPorId(id);

        if (!empresa.getNombre().equalsIgnoreCase(datos.getNombre())
                && empresaRepository.existsByNombreIgnoreCase(datos.getNombre())) {
            throw new IllegalArgumentException(
                    "Ya existe otra empresa con ese nombre.");
        }

        empresa.setNombre(datos.getNombre());
        empresa.setDireccion(datos.getDireccion());
        empresa.setTelefono(datos.getTelefono());
        empresa.setDetalles(datos.getDetalles());

        return empresaRepository.save(empresa);
    }

    public void eliminar(Long id) {
        if (practicaRepository.existsByEmpresaId(id)) {
            throw new IllegalArgumentException(
                    "No se puede eliminar la empresa porque está asociada a prácticas profesionales.");
        }

        Empresa empresa = buscarPorId(id);
        empresaRepository.delete(empresa);
    }
}
