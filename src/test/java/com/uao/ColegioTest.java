package com.uao;

import com.uao.parcialpoo.Colegio;
import com.uao.parcialpoo.Estudiante;
import com.uao.parcialpoo.Profesor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ColegioTest {
    
    @Test
    public void testAgregarProfesorYEstudiante() {
        Colegio c = new Colegio();
        Profesor p = new Profesor("Ana", "Av 1", "444", "1985-01-01", "1001", "Math", 25000, 80);
        Estudiante e = new Estudiante("Juan", "Calle 1", "111", "2010-01-01", "E001", "9°");
        
        c.agregarProfesor(p);
        c.agregarEstudiante(e);
        
        assertNotNull(c);
    }
}