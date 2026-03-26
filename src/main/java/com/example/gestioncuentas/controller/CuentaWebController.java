package com.example.gestioncuentas.controller;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.gestioncuentas.model.Cuenta;
import com.example.gestioncuentas.service.CuentaService;

import org.springframework.ui.Model;


@Controller
@RequestMapping("/web/cuentas")
public class CuentaWebController {

    @Autowired
    private CuentaService service;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cuentas", service.listarCuentas());
        return "cuentas";
    }

    @GetMapping("/nueva")
    public String nuevaCuenta(Model model) {
        model.addAttribute("cuenta", new Cuenta());
        return "nuevaCuenta";
    }

    @PostMapping
    public String crearCuenta(Cuenta cuenta) {
        service.crearCuenta(cuenta);
        return "redirect:/web/cuentas";
    }

    @GetMapping("/{iban}/editar")
    public String editar(@PathVariable String iban, Model model) {
        model.addAttribute("cuenta", service.obtenerCuenta(iban));
        return "nuevaCuenta";
    }

    @PostMapping("/{iban}/actualizar")
    public String actualizar(@PathVariable String iban, Cuenta datos) {
        service.actualizarCuenta(iban, datos);
        return "redirect:/web/cuentas";
    }

    @GetMapping("/{iban}/borrar")
    public String borrar(@PathVariable String iban) {
        service.borrarCuenta(iban);
        return "redirect:/web/cuentas";
    }

    @GetMapping("/{iban}/movimientos")
    public String movimientos(@PathVariable String iban, Model model) {
        model.addAttribute("cuenta", service.obtenerCuenta(iban));
        model.addAttribute("movimientos", service.movimientosDe(iban));
        return "movimientos";
    }

    @GetMapping("/{iban}/movimientos/nuevo")
    public String nuevoMovimiento(@PathVariable String iban, Model model) {
        model.addAttribute("iban", iban);
        return "nuevoMovimiento";
    }

    @PostMapping("/{iban}/movimientos")
    public String crearMovimiento(@PathVariable String iban, BigDecimal importe) {
        service.agregarMovimiento(iban, importe);
        return "redirect:/web/cuentas/" + iban + "/movimientos";
    }
}
