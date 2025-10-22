package com.uao;

import com.uao.parcialpoo.Profesor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProfesorTest {
    
    @Test
    public void testCalcularSalarioTotal() {
        Profesor p = new Profesor("Test", "Dir", "123", "1980-01-01", "1000", "Math", 20000, 100);
        double esperado = 20000 * 100 * 1.20;
        assertEquals(esperado, p.calcularSalarioTotal(), 0.01);
    }
    
    @Test
    public void testCalcularPrestaciones() {
        Profesor p = new Profesor("Test", "Dir", "123", "1980-01-01", "1000", "Math", 20000, 100);
        double salarioTotal = 20000 * 100 * 1.20;
        double esperado = salarioTotal * 0.17;
        assertEquals(esperado, p.calcularPrestaciones(), 0.01);
    }
}