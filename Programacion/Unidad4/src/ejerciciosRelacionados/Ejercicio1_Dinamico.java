package Unidad4.src.ejerciciosRelacionados;

import java.util.Scanner;

public class Ejercicio1_Dinamico {

    // Pila con vector dinamico. Cambia de tamaño al insertar y borrar.
    // El atributo total solo es informativo.

    int []vector=new int[0];//empieza vacio
    int total=0;

    public int[] push(int numero){
        int []nuevo=new int[vector.length+1];//aumenta una posicion mas
        for(int i=0;i<vector.length;i++){
            nuevo[i]=vector[i];//copiamos los que ya habia
        }
        nuevo[nuevo.length-1]=numero;//el nuevo va al final
        vector=nuevo;
        total=vector.length;
        return vector;
    }

    public int pop(){
        int eliminado=vector[vector.length-1];//el ultimo
        int []nuevo=new int[vector.length-1];//una posicion menos
        for(int i=0;i<nuevo.length;i++){
            nuevo[i]=vector[i];
        }
        vector=nuevo;
        total=vector.length;
        return eliminado;
    }

    public static void main(String[] args) {

        Scanner leer=new Scanner(System.in);
        Ejercicio1b pila=new Ejercicio1b();//creamos la pila
        int leer_usu=0;

        while (leer_usu!=-1){
            System.out.println("------------------------------------------");
            System.out.println("1. Insertar numero (push)");
            System.out.println("2. Eliminar numero (pop)");
            System.out.println("3. Mostrar la pila");
            System.out.println("-1. Salir");
            System.out.print("Elige una de las opciones anteriores : ");
            leer_usu=leer.nextInt();leer.nextLine();
            System.out.println("------------------------------------------");

            if(leer_usu==1){
                System.out.print("Ingresa un numero : ");
                int num_usu=leer.nextInt();leer.nextLine();
                pila.push(num_usu);
                System.out.println("Número almacenado correctamente!!");
            }
            else if(leer_usu==2){
                if(pila.vector.length>0){ //controlamos que no este vacia
                    System.out.println("Se ha eliminado el numero : "+pila.pop());
                }else{
                    System.out.println("La lista esta vacia");
                }
            }
            else if(leer_usu==3){
                for(int i=0;i<pila.vector.length;i++){
                    System.out.print(pila.vector[i]+" ,");
                }
                System.out.println();
                System.out.println("Total de números : "+pila.total);
            }
            else if(leer_usu!=-1){
                System.out.println("Esa opcion no es valida");
            }
        }
        System.out.println(" Hasta pronto!! ");
    }
}
