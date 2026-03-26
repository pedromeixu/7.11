package com.example.gestioncuentas.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.gestioncuentas.model.Cuenta;
import com.example.gestioncuentas.model.Movimiento;
import com.example.gestioncuentas.repository.CuentaRepository;
import com.example.gestioncuentas.repository.MovimientoRepository;

@Service
public class CuentaService {

    @Autowired
    private CuentaRepository cuentaRepo;

    @Autowired
    private MovimientoRepository movRepo;

    // CRUD de CUENTAS

    // CREATE
    public Cuenta crearCuenta(Cuenta c) {
        c.setSaldo(BigDecimal.ZERO);
        return cuentaRepo.save(c);
    }

    // READ (una)
    public Cuenta obtenerCuenta(String iban) {
        return cuentaRepo.findById(iban).orElseThrow();
    }

    // READ (todas)
    public List<Cuenta> listarCuentas() {
        return cuentaRepo.findAll();
    }

    // UPDATE (solo alias, el saldo lo gestionan los movimientos)
    public Cuenta actualizarCuenta(String iban, Cuenta datos) {
        Cuenta c = obtenerCuenta(iban);
        c.setAlias(datos.getAlias());
        return cuentaRepo.save(c);
    }

    // DELETE
    public void borrarCuenta(String iban) {
        cuentaRepo.deleteById(iban);
    }

    // MOVIMIENTOS

    // CREATE (única operación permitida)
    public Movimiento agregarMovimiento(String iban, BigDecimal importe) {
        Cuenta c = obtenerCuenta(iban);

        Movimiento m = new Movimiento();
        m.setFechaHora(LocalDateTime.now());
        m.setImporte(importe);

        // relación bidireccional simplificada
        c.agregarMovimiento(m);

        cuentaRepo.save(c);

        return m;
    }

    // READ (movimientos de una cuenta)
    public List<Movimiento> movimientosDe(String iban) {
        return movRepo.findByCuentaIban(iban);
    }
}
