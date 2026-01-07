package com.example.test.controller;

import org.junit.jupiter.api.Test;

import com.jayway.jsonpath.internal.function.sequence.Index;

import com.example.test.controller.IndexController;

public class IndexControllerTest {
    @Test
    public void welcomeNullTest() {
        IndexController indexController = new IndexController();
        String[] paramArray = null;
        String esperado = "El array esta vacio";
        String resultado = indexController.welcome(paramArray);
        assert (esperado.equals(resultado));
    }

    @Test
    public void welcomeWithAllNulls() {
        IndexController indexController = new IndexController();
        String[] paramArray = { null, null, null };
        String esperado = "param[0]null\n" + "param[1]null\n" + "param[2]null\n";
        String resultado = indexController.welcome(paramArray);
        assert (esperado.equals(resultado));

    }

    @Test
    public void welcomeWithValues() {
        IndexController indexController = new IndexController();
        String[] paramArray = { "juan", "pedro", "ana" };
        String esperado = "param[0]Juan\nparam[1]pedro\nparam[2]ana\n";
        String resultado = indexController.welcome(paramArray);
        assert (esperado.equals(resultado));
    }

    @Test
    public void welcomeWithFirstEmpty() {
        IndexController indexController = new IndexController();
        String[] paramArray = { "", "hola" };
        String esperado = "param[0]\nparam[1]hola\n";
        String resultado = indexController.welcome(paramArray);
        assert (esperado.equals(resultado));
    }

    @Test
    public void welcomeWithEmptyArray() {
        IndexController indexController = new IndexController();
        String[] paramArray = new String[0];
        String esperado = "";
        String resultado = indexController.welcome(paramArray);
        assert (esperado.equals(resultado));
    }

}
