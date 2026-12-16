package Unidad4.src.ejerciciosRelacionados;

import java.util.Scanner;

public class Ejercicio6 {

    // Indica si una frase es palindroma(se puede leer igual de izquierda a derecha quede derecha a izquierda)

    public static String quitarEspacios(String frase){
        return frase.replace(" ",""); //quita los espacios
    }

    public static boolean comparar(String frase){//recibe un String y devuelve true si es polindroma
        String alReves="";//vacio

        for(int i=frase.length()-1;i>=0;i--){ //recorremos la palabra desde el final
            alReves=alReves+frase.charAt(i); //coge la letra de la posicion i y la coloca al final
        }
        return frase.equals(alReves);
    }

    public static void main(String[] args) {

        Scanner leer=new Scanner(System.in);

        System.out.print("Escribe una frase (sin tildes ) : ");
        String frase=leer.nextLine();

        frase=frase.toLowerCase(); //todo en minusculas
        frase=quitarEspacios(frase);

        if(comparar(frase)){
            System.out.println("Es palindroma");
        }else{
            System.out.println("No es palindroma");
        }
    }
}
