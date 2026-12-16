package Unidad4.src.ejerciciosRelacionados;

import java.util.Scanner;

public class Ejercicio5 {

    // Suma, producto y media de dos matrices de x filas y 3 columnas

    public static void rellenar(int [][]matriz){

        for(int i=0;i<matriz.length;i++){
            for(int j=0;j<matriz[i].length;j++){

                matriz[i][j]=(int)(Math.random()*10)+1;//se rellena cn un aleatorio entre 1 y 10
            }
        }
    }

    public static void mostrar(int [][]matriz){

        for(int i=0;i<matriz.length;i++){
            for(int j=0;j<matriz[i].length;j++){

                System.out.print(matriz[i][j]+" | ");
            }
            System.out.println();
        }
    }

    public static int[][] calcular(int [][]a, int [][]b){
        int [][]resultado=new int[a.length][3];

        for(int i=0;i<a.length;i++){
            //columna 0 es la suma de las columnas 0
            resultado[i][0]=a[i][0]+b[i][0];

            //columna 1 es el producto de las columnas 1
            resultado[i][1]=a[i][1]*b[i][1];

            //columna 2 es la media entera de las columnas 2
            resultado[i][2]=(a[i][2]+b[i][2])/2;
        }
        return resultado;
    }

    public static void main(String[] args) {

        Scanner leer=new Scanner(System.in);

        System.out.print("Cuantas filas quieres : ");
        int x=leer.nextInt();leer.nextLine();

        while(x<=0){
            System.out.print("Introduce un numero mayor que 0 : ");
            x=leer.nextInt();leer.nextLine();
        }
        // matrices con el numero de filas del usuario y 3 columnas
        int [][]a=new int[x][3];
        int [][]b=new int[x][3];
        rellenar(a);
        rellenar(b);

        System.out.println("Matriz A  : ");
        mostrar(a);

        System.out.println("Matriz B : ");
        mostrar(b);

        System.out.println("Resultado (suma, producto, media) : ");
        mostrar(calcular(a,b));
    }
}
