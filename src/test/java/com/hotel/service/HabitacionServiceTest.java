package com.hotel.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class HabitacionServiceTest {

    @Mock
    private HabitacionRepository repository;

    @Mock
    private FechaProvider fechaProvider;

    private HabitacionService service;
    private final LocalDate HOY = LocalDate.of(2026, 12, 4);

    @BeforeEach
    void setUp() {
        service = new HabitacionService(repository, fechaProvider);
    }

    @Test
    void test1_registroExitoso() {
        lenient().when(fechaProvider.hoy()).thenReturn(HOY);

        String r = service.registrar("101", "Rodrigo", HOY.plusDays(1));

        assertEquals("El registro ha sido exitoso", r);
        verify(repository, times(1)).guardar("101", "Rodrigo", HOY.plusDays(1));
    }

    @Test
    void test2_habitacionInvalida() {
        String r = service.registrar("401", "Rodrigo", HOY.plusDays(1));

        assertEquals("Ingrese una habitación valida", r);
        verify(repository, never()).guardar(anyString(), anyString(), any());
    }

    @Test
    void test3_nombreConMenosDeCuatroCaracteres() {
        String r = service.registrar("101", "Ana", HOY.plusDays(1));

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", r);
        verify(repository, never()).guardar(anyString(), anyString(), any());
    }

    @Test
    void test4_fechaNoMayorALaActual() {
        lenient().when(fechaProvider.hoy()).thenReturn(HOY);

        String r = service.registrar("101", "Rodrigo", HOY);

        assertEquals("Debe ingresar una fecha valida", r);
        verify(repository, never()).guardar(anyString(), anyString(), any());
    }

    @Test
    void test5_campoEnBlanco() {
        String r = service.registrar("", "Rodrigo", HOY.plusDays(1));

        assertEquals("Debe ingresar los datos requeridos", r);
        verify(repository, never()).guardar(anyString(), anyString(), any());
    }
}