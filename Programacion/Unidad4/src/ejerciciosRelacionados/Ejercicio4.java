package Unidad4.src.ejerciciosRelacionados;

import java.util.Scanner;

public class Ejercicio4 {

    // Comprueba cuantos aciertos tiene el usuario en la bonoloto

    public static void main(String[] args) {

        Scanner leer=new Scanner(System.in);

        int []correctos={3,12,19,27,38,45};//numeros premiados
        int []usuario=new int[6];//num max de espacios
        int aciertos=0;

        for(int i=0;i<usuario.length;i++){
            boolean valido=false;
            while(valido==false){
                System.out.print("Numero "+(i+1)+" (del 1 al 49) : ");
                usuario[i]=leer.nextInt();leer.nextLine();
                valido=true;

                if(usuario[i]<1 || usuario[i]>49){
                    valido=false;
                }
                for(int j=0;j<i;j++){ //no se puede repetir
                    if(usuario[i]==usuario[j]){
                        valido=false;
                    }
                }
                if(valido==false){
                    System.out.println("Numero no valido o repetido");
                }
            }
        }

        //comparamos cada numero del usuario con los premiados
        for(int i=0;i<usuario.length;i++){
            for(int j=0;j<correctos.length;j++){
                if(usuario[i]==correctos[j]){
                    aciertos++;
                }
            }
        }

        System.out.println("Has tenido "+aciertos+" aciertos");
    }
}
