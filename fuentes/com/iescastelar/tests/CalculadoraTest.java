package com.iescastelar.tests;

import com.iescastelar.Calculadora;

class CalculadoraTest{
    final Calculadora calculadora = new Calculadora();

    @Test
    void sumarDosNumerosPositivos(){
        assertEquals(5, calculadora.sumar(2,3));
    }
}