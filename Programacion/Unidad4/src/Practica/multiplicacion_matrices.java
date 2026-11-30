package Practica;
public class multiplicacion_matrices{



    public static void main (String[] args){


        //creao las matrices
        //matriz con una fiorma visual
        int[][] matriz1={
            {3,4,},
            {6,8,}
            
        };
        //diferente forma de crear una matriz
        int[][] matriz2={{2,6},{4,8,}};

        //llamar el procedimiento 

        multiplica_matriz(matriz1, matriz2);


    }


    public static void multiplica_matriz(int[][] matriz1, int[][]matriz2){
        //se crea una matrz para guardar  el resultado de la multiplicacion
        int [][] matrizProducto={{1,2},{3,4}};

        if(matriz1.length==3){
            System.out.println("probando... no cuenta vectore");
        }
        else if(matriz1.length==2){
            System.out.println("cuenta vectores...");
        }

        if(matriz1[1].length==3){
            System.out.println("NO cuenta los valores de un vector");
        }else if(matriz1[1].length==1){
            System.out.println("Cuenta si tiene dentro ese  vector");
        }
        else if(matriz1[1].length==2){
            System.out.println("Cuenta los valores de un vector");
        }

        if (matriz1.length!=2||matriz2.length!=2  && matriz1[1].length!=2|| matriz2[1].length!=2){
            // condicional para evitar matrices mas grandes que una de 2x2

            System.out.println("La matriz introducida tiene que ser una de 2x2 dimensiones");
        }else{

            matrizProducto[0][0]=(matriz1[0][0]*matriz2[0][0]) +(matriz1[0][1]*matriz2[1][0]);// posicion 00 de la matriz resultante
            matrizProducto[0][1]=(matriz1[0][0]*matriz2[0][1]) +(matriz1[0][1]*matriz2[1][1]);// posicion 01 de la matriz resultante
            matrizProducto[1][0]=(matriz1[1][0]*matriz2[0][0]) +(matriz1[1][1]*matriz2[1][0]);// posicion 10 de la matriz resultante
            matrizProducto[1][1]=(matriz1[1][0]*matriz2[0][1]) +(matriz1[1][1]*matriz2[1][1]);// posicion 11 de la matriz resultante

            //imprime matriz
            for(int i=0;i<matrizProducto.length;i++){//recorre filas
                for(int j=0;j<matrizProducto[i].length;j++){//recorre columnas de cada fila
                    System.out.print("(");
                    System.out.print(matrizProducto[i][j]);
                    System.out.print(")");
                }
                System.out.println();

                //se puede sumar en el indice 
            }


        }  

        // for(int i=0; i<matriz1.length;i++){

        // }  






    }

}