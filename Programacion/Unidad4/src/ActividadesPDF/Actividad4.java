package ActividadesPDF;

import java.util.Scanner;

public class Actividad4 {


    public static void main(String[] args) {
        
        int []notas_almacenadas={0};
        int contador=0;
        int media=0;
        int suma=0;
        int notaAlta=0;
        int notaBaja=10;
        int cantAprob=0;
        int cantSusp=0;



        Scanner leer=new Scanner(System.in);
        System.out.println("Ingresa las notas y sales con -1");
        int leer_usu=leer.nextInt();leer.nextLine();
        
        while (leer_usu!=-1){
            System.out.println("Ingresa el siguiente número");
            leer_usu=leer.nextInt();leer.nextLine();
            contador++;
            suma=suma+leer_usu;
            if(leer_usu>=5){//notas mayores de 5
                cantAprob++;
            }
            else if(leer_usu>5){
                cantSusp++;
            }

            if(notaAlta>leer_usu){
                notaAlta=leer_usu;//guarda la nota mas alta

            }
            else if (notaBaja< leer_usu){
                notaBaja=leer_usu; //guarda la nota mas baja que ingrese
            }
            

            

        }
        
        media=suma/contador;
        for(i=0;i<notas_almacenadas.length;i++)
        System.out.println("");


    }
    


}
