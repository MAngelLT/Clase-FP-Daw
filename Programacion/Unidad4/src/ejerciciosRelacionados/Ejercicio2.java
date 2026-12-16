package Unidad4.src.ejerciciosRelacionados;

import java.util.Scanner;

public class Ejercicio2 {

    // Pide numeros y los muestra ordenados de mayor a menor con el metodo burbuja

    public static void mostrar(int []vector){
        for(int i=0;i<vector.length;i++){
            System.out.print(vector[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner leer=new Scanner(System.in);

        System.out.print("Cuantos numeros quieres introducir : ");
        int cantidad=leer.nextInt();leer.nextLine();

        while(cantidad<=0){ //tiene que ser mayor que 0
            System.out.print("Introduce un numero mayor que 0 : ");
            cantidad=leer.nextInt();leer.nextLine();
        }

        int []vector=new int[cantidad];

        for(int i=0;i<vector.length;i++){
            System.out.print("Numero "+(i+1)+" : ");
            vector[i]=leer.nextInt();leer.nextLine();
        }

        System.out.println("Vector original : ");
        mostrar(vector);

        //metodo burbuja, de mayor a menor
        for(int i=0;i<vector.length-1;i++){
            for(int j=0;j<vector.length-i-1;j++){
                if(vector[j]<vector[j+1]){ //si el siguiente es mayor se cambian
                    int temp=vector[j];
                    vector[j]=vector[j+1];
                    vector[j+1]=temp;
                }
            }
        }

        System.out.println("Vector ordenado : ");
        mostrar(vector);
    }
}
