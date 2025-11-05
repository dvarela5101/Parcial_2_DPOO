package Excepciones;
public class NoEsCuadraticaException extends Exception {
    public NoEsCuadraticaException( double b, double c){
        super(" el termino A en la funcion: "+ b +"X"+" + "+ c + " es 0 ");

    }

}
