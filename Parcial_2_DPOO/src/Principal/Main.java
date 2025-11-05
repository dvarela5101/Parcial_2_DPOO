package Principal;

import logica.Parcial;
import Excepciones.NoEsCuadraticaException;
import Excepciones.DiscriminanteNegativoException;

public class Main {
    public static void main(String[] args) {
        Parcial p = new Parcial();

        try {
            double[] r1 = p.nuevoCalculo(1, 0, 1); // disc = -4
            System.out.println("Case 1 (disc<0) roots: " + r1[0] + ", " + r1[1]);
        } catch (NoEsCuadraticaException e) {
            System.out.println("Case 1: Not quadratic: " + e.getMessage());
        } catch (DiscriminanteNegativoException e) {
            System.out.println("Case 1: Discriminant exception: " + e.getMessage());
        }

        try {
            double[] r2 = p.nuevoCalculo(1, -3, 2); // disc = 1
            System.out.println("Case 2 (disc>=0) roots: " + r2[0] + ", " + r2[1]);
        } catch (NoEsCuadraticaException e) {
            System.out.println("Case 2: Not quadratic: " + e.getMessage());
        } catch (DiscriminanteNegativoException e) {
            System.out.println("Case 2: Discriminant exception: " + e.getMessage());
        }

        try {
            double[] r3 = p.nuevoCalculo(0, 2, 3);
            System.out.println("Case 3 roots: " + r3[0] + ", " + r3[1]);
        } catch (NoEsCuadraticaException e) {
            System.out.println("Case 3: Not quadratic: " + e.getMessage());
        } catch (DiscriminanteNegativoException e) {
            System.out.println("Case 3: Discriminant exception: " + e.getMessage());
        }

        Parcial p2 = new Parcial();
        try {
            double[] r4 = p2.calcularRaices();
            System.out.println("Case 4 roots: " + r4[0] + ", " + r4[1]);
        } catch (NoEsCuadraticaException e) {
            System.out.println("Case 4: Not quadratic (as expected): " + e.getMessage());
        } catch (DiscriminanteNegativoException e) {
            System.out.println("Case 4: Discriminant exception: " + e.getMessage());
        }
    }
}
