package Practica;

import java.util.Scanner;

public class m_dinamica_m_estatica {

    public static void main(String[] args) {
        

        int [][] matriz_d=new int[5][5];

        //NO HACER ESTO para ingresar los datos en una matriz dinamica
        matriz_d[0][0]=2;


        int[][] matriz_statica={{2,4,1,2,2},{1,1,3,4,1},{5,3,1,1,1},{3,1,2,4,1},{5,2,3,5,4}};
    

        for(int i=0;i<matriz_statica.length;i++){
            for(int j=0;j<matriz_statica[i].length;j++){

                System.out.print(matriz_statica[i][j]+" ,");
            }
        }
        Scanner sc=new Scanner(System.in);

        


        // for(int i=0;i<matriz_d.length;i++){//forma correcta para guardar inf en una matriz dinamica
        //     for(int j=0;i<matriz_d[j].length;j++){
        //         matriz_d[i][2]=sc.nextInt();
        // }
        // }
    }
    
}
