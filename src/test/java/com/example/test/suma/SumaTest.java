package com.example.test.suma;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.test.suma.Suma;

public class SumaTest {
    Suma suma = new Suma();

    @BeforeAll
    public static void beforeAll() {
        System.out.println("desde before all");
    }

    @BeforeEach
    public void before() {
        System.out.println("desde before each");

        suma = new Suma();
    }

    @AfterEach
    public void after() {
        System.out.println("desde after each");
        suma = null;
    }

    @Test
    public void testSumarNegativos() {
        int resultado = suma.sumar(-2, -3);
        assertEquals(-5, resultado);
    }

    @Test
    public void testSumarCeros() {
        int resultado = suma.sumar(0, 0);
        assertEquals(0, resultado);
    }

    @Test
    public void testSumar() {
        int resultado = suma.sumar(2, 3);
        assertEquals(5, resultado);
    }

}
