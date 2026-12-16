package Unidad4.src.ejerciciosRelacionados;

import java.util.Scanner;

public class Ejercicio7 {

    // Sorteo de 5 temas para las oposiciones

    public static int[] generar(){
        int []bolas=new int[5];

        for(int i=0;i<bolas.length;i++){

            boolean repetido=true;
            while(repetido){ //bucle para crear vector aleatorio con numeros que no se repitan

                bolas[i]=(int)(Math.random()*65)+1;//aleatorio entre 1 y 65 
                repetido=false;

                for(int j=0;j<i;j++){ //miramos los anteriores

                    if(bolas[i]==bolas[j]){
                        repetido=true;
                    }
                }
            }
        }
        return bolas;
    }

    public static int[] validar(int []bolas, int []opositor){
        int total=0;

        //primero contamos las coincidencias para saber el tamaño
        for(int i=0;i<bolas.length;i++){
            for(int j=0;j<opositor.length;j++){

                if(bolas[i]==opositor[j]){
                    total++;
                }
            }
        }

        int []coinciden=new int[total];
        int posicion=0;

        for(int i=0;i<bolas.length;i++){
            for(int j=0;j<opositor.length;j++){

                if(bolas[i]==opositor[j]){

                    coinciden[posicion]=bolas[i];
                    posicion++;

                }
            }
        }

        //ordenamos de menor a mayor con burbuja
        for(int i=0;i<coinciden.length-1;i++){
            for(int j=0;j<coinciden.length-i-1;j++){

                if(coinciden[j]>coinciden[j+1]){

                    int num_temp=coinciden[j];
                    coinciden[j]=coinciden[j+1];
                    coinciden[j+1]=num_temp;
                }
            }
        }
        return coinciden;
    }

    public static void main(String[] args) {

        Scanner leer=new Scanner(System.in);
        int []opositor={4,11,23,34,35,36,39,50,60,65};
        int []bolas=new int[0];//vacio hasta que se genere
        int leer_usu=0;

        while (leer_usu!=-1){
            System.out.println("------------------------------------------");
            System.out.println("1. Sacar las bolas");
            System.out.println("2. Comprobar coincidencias");
            System.out.println("-1. Salir");
            System.out.print("Elige una de las opciones anteriores : ");
            leer_usu=leer.nextInt();leer.nextLine();
            System.out.println("------------------------------------------");

            if(leer_usu==1){// saca las bolas
                bolas=generar();
                System.out.print("Bolas : ");
                for(int i=0;i<bolas.length;i++){
                    System.out.print(bolas[i]+" ");
                }
                System.out.println();
            }
            else if(leer_usu==2){// comprueba si coincide

                if(bolas.length==0){
                    System.out.println("Primero tienes que sacar las bolas");
                }else{
                    int []coinciden=validar(bolas,opositor);

                    if(coinciden.length==0){
                        System.out.println("No hay temas coincidentes. Lo siento");
                    }else{
                        System.out.print("Temas coincidentes: ");
                        for(int i=0;i<coinciden.length;i++){
                            System.out.print(coinciden[i]);
                            if(i<coinciden.length-1){
                                System.out.print(", ");
                            }
                        }
                        System.out.println(". Enhorabuena");
                    }
                }
            }
            else if(leer_usu!=-1){// evita que se  elijan un numero ajeno a las opciones 
                System.out.println("Esa opcion no es valida");
            }
        }

        System.out.println(" Hasta pronto!! ");


    }
}
