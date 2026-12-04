package com.hotel.service;

import java.time.LocalDate;

public class HabitacionService {

    static final String MSG_OK = "El registro ha sido exitoso";
    static final String MSG_HABITACION = "Ingrese una habitación valida";
    static final String MSG_CLIENTE = "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
    static final String MSG_FECHA = "Debe ingresar una fecha valida";
    static final String MSG_BLANCO = "Debe ingresar los datos requeridos";

    private final HabitacionRepository repository;
    private final FechaProvider fechaProvider;

    public HabitacionService(HabitacionRepository repository, FechaProvider fechaProvider) {
        this.repository = repository;
        this.fechaProvider = fechaProvider;
    }

    public String registrar(String habitacion, String cliente, LocalDate fechaReserva) {
        if (estaEnBlanco(habitacion) || estaEnBlanco(cliente) || fechaReserva == null) {
            return MSG_BLANCO;
        }
        if (!habitacionValida(habitacion)) {
            return MSG_HABITACION;
        }
        if (!clienteValido(cliente)) {
            return MSG_CLIENTE;
        }
        if (!fechaReserva.isAfter(fechaProvider.hoy())) {
            return MSG_FECHA;
        }
        repository.guardar(habitacion, cliente, fechaReserva);
        return MSG_OK;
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