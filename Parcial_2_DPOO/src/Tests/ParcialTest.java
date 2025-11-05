package logica;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import Excepciones.DiscriminanteNegativoException;
import Excepciones.NoEsCuadraticaException;

class ParcialTest {

    @Test
    void casoConDiscriminanteNegativo_devuelveNaN() throws NoEsCuadraticaException, DiscriminanteNegativoException {
        Parcial p = new Parcial();
        double[] raices = p.nuevoCalculo(1.0, 0.0, 1.0);

        assertNotNull(raices, "El arreglo de raíces no debe ser null");
        assertEquals(2, raices.length, "Deben retornarse dos raíces");
        assertTrue(Double.isNaN(raices[0]), "Con disc<0, la raíz 1 es NaN en la implementación actual");
        assertTrue(Double.isNaN(raices[1]), "Con disc<0, la raíz 2 es NaN en la implementación actual");
    }

    @Test
    void discriminanteNoNegativo_lanzaDiscriminanteNegativoException() {
        Parcial p = new Parcial();
        // a=1, b=2, c=1 -> disc = 4 - 4 = 0 (>=0) -> rama 'else' lanza DiscriminanteNegativoException
        assertThrows(DiscriminanteNegativoException.class, () -> p.nuevoCalculo(1.0, 2.0, 1.0));
    }

    @Test
    void noEsCuadratica_lanzaNoEsCuadraticaException() {
        Parcial p = new Parcial();
        // a=0 -> esCuadratica() == false -> lanza NoEsCuadraticaException
        assertThrows(NoEsCuadraticaException.class, () -> p.nuevoCalculo(0.0, 5.0, 3.0));
    }
}
