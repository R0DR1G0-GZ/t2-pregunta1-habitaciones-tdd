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
        if (!habitacion.matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }
        repository.guardar(habitacion, cliente, fechaReserva);
        return "El registro ha sido exitoso";
    }
}