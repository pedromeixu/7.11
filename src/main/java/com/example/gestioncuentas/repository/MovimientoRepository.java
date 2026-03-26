package com.example.gestioncuentas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestioncuentas.model.Movimiento;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    List<Movimiento> findByCuentaIban(String iban);
}