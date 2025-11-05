package logica;
import Excepciones.DiscriminanteNegativoException;
import Excepciones.NoEsCuadraticaException;

public class Parcial {


    private double a;
    private double b;
    private double c;
    private double[] ultimoResultado;
    private double discriminante(){
        double discriminante = (Math.pow(b, 2)) - (4*a*c);
        return discriminante;
    }
    private boolean esCuadratica(){
        return a != 0;
    }

    public double[] calcularRaices() throws NoEsCuadraticaException, DiscriminanteNegativoException{
        double[] raices = new double[2];
        if (esCuadratica()) {
            double disc = discriminante();
            if (disc <0){

            
            raices[0] = (-b + Math.sqrt(disc)) / (2 * a);
            raices[1] = (-b - Math.sqrt(disc)) / (2 * a);
            }
            else throw new DiscriminanteNegativoException(disc);

            //excepcion discriminante menor que 0 -> raiz imaginaria
        }
        else {
            throw new NoEsCuadraticaException(this.b, this.c);
            //Excepcion no es una funcion cuadratica 
        }
        this.ultimoResultado =  raices;
        return this.ultimoResultado;
    }

    public double[]  nuevoCalculo(double a, double b , double c) throws NoEsCuadraticaException, DiscriminanteNegativoException {// ojo aca con la excepcion
        this.a =  a;
        this.b =  b;
        this.c =  c;
        this.ultimoResultado = calcularRaices();
        return this.ultimoResultado;
    }

}
