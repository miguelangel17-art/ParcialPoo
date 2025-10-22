package com.uao;

import com.uao.parcialpoo.Estudiante;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EstudianteTest {
    
    @Test
    public void testCreacionEstudiante() {
        Estudiante e = new Estudiante("Juan", "Calle 1", "111", "2010-01-01", "E001", "9°");
        assertNotNull(e);
        assertTrue(e.toString().contains("Juan"));
    }
}