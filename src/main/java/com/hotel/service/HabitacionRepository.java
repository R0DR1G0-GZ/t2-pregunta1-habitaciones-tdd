package com.hotel.service;

import java.time.LocalDate;

public interface HabitacionRepository {
    void guardar(String habitacion, String cliente, LocalDate fecha);
}