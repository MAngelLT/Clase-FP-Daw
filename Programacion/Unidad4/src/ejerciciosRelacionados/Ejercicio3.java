package Unidad4.src.ejerciciosRelacionados;

import java.util.Scanner;

public class Ejercicio3 {

    // Funcion que devuelve el maximo y el minimo de un array

    public static int[] maximoMinimo(int []vector){
        int maximo=vector[0];
        int minimo=vector[0];

        for(int i=1;i<vector.length;i++){
            if(vector[i]>maximo){//busca el mayor
                maximo=vector[i];
            }
            if(vector[i]<minimo){//busca el menor
                minimo=vector[i];
            }
        }

        int []resultado={maximo,minimo};
        return resultado;
    }

    public static void main(String[] args) {

        Scanner leer=new Scanner(System.in);

        System.out.print("Cuantos numeros quieres introducir : ");
        int cantidad=leer.nextInt();leer.nextLine();

        while(cantidad<=0){
            System.out.print("Introduce un numero mayor que 0 : ");
            cantidad=leer.nextInt();leer.nextLine();
        }

        int []vector=new int[cantidad];

        for(int i=0;i<vector.length;i++){
            System.out.print("Numero "+(i+1)+" : ");
            vector[i]=leer.nextInt();leer.nextLine();
        }

        int []resultado=maximoMinimo(vector);

        System.out.println("El valor maximo es : "+resultado[0]);
        System.out.println("El valor minimo es : "+resultado[1]);
    }
}
