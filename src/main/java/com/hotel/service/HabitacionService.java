package com.hotel.service;

import java.time.LocalDate;

public class HabitacionService {

    private final HabitacionRepository repository;
    private final FechaProvider fechaProvider;

    public HabitacionService(HabitacionRepository repository, FechaProvider fechaProvider) {
        this.repository = repository;
        this.fechaProvider = fechaProvider;
    }


    public String registrar(String habitacion, String cliente, LocalDate fechaReserva) {
        if (estaEnBlanco(habitacion) || estaEnBlanco(cliente) || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        if (!habitacionValida(habitacion)) {
            return "Ingrese una habitación valida";
        }
        if (!clienteValido(cliente)) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!fechaReserva.isAfter(fechaProvider.hoy())) {
            return "Debe ingresar una fecha valida";
        }
        repository.guardar(habitacion, cliente, fechaReserva);
        return "El registro ha sido exitoso";
    }

    private boolean estaEnBlanco(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    private boolean habitacionValida(String habitacion) {
        return habitacion.matches("[123][0-9]{2}");
    }

    private boolean clienteValido(String cliente) {
        return cliente.trim().replaceAll("[^\\p{L}]", "").length() >= 4;
    }
}