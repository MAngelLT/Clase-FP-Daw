package Unidad4.src.ActividadesPDF;

public class Actividad3 {

    //Actividad Suma de 2 matrices


    public static void main(String[] args) {
        

        int[][] matriz_A={
            {2,0,1},
            {3,0,0},
            {5,1,1}
        };

        int[][] matriz_B={
            {2,0,1},
            {3,0,0},
            {5,1,1}
        };


        sumaMatrices(matriz_A, matriz_B);

    }    

    public static int[][] sumaMatrices(int[][] a,int[][] b){
        int[][] c={
            {0,0,0},
            {0,0,0},
            {0,0,0},


        };
      //realiza en c la suma de a y b

        for(int i=0;i<a.length;i++){ // recorre la fila de la matriz a, 
            for(int j=0;j<b.length;j++){ // recorre la fila de la  matriz b
                c[i][j]=a[i][j]+b[i][j];// sustituye el contenido de una posicion de la  matriz C por la suma de la matriz A y B en la misma posicion
            }
        }
        return c;


    }

}