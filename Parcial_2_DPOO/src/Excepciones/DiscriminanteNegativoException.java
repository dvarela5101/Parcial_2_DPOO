package Excepciones;
public class DiscriminanteNegativoException extends Exception {
    public DiscriminanteNegativoException(double disc) {
        super("El discriminante(" + disc+ ") es negativo, la ecuación tiene raíces complejas.");
    }
}
