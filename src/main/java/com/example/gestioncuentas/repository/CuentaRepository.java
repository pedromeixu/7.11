package com.example.gestioncuentas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestioncuentas.model.Cuenta;
import com.example.gestioncuentas.model.Movimiento;

public interface CuentaRepository extends JpaRepository<Cuenta, String> {}