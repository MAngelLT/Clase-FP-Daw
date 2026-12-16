package ejerciciosRelacionados;

import java.util.Scanner;

public class Ejercicio1_Estatico {

    // Pila con vector estatico. El tamaño no cambia.
    // El atributo total marca el tope de la pila.

    int []vector=new int[10];//caben 10 numeros
    int total=0;//cuantos hay guardados

    public int[] push(int numero){
        vector[total]=numero;//se guarda en el primer hueco libre
        total++;
        return vector;
    }

    public int pop(){
        total--;//se reduce en -1
        return vector[total];//devolvemos el que estaba arriba
    }

    public static void main(String[] args) {

        Scanner leer=new Scanner(System.in);
        Ejercicio1_Estatico pila=new Ejercicio1_Estatico();//creamos la pila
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

            if(leer_usu==1){//Inserta un numero

                if(pila.total<pila.vector.length){ //controlamos que no este llena

                    System.out.print("Ingresa un numero : ");
                    int num_usu=leer.nextInt();leer.nextLine();
                    pila.push(num_usu);
                    System.out.println("Número almacenado correctamente!!");

                }else{
                    System.out.println("La lista esta llena");
                }
            }
            else if(leer_usu==2){//Elimina un numero

                if(pila.total>0){ //controlamos que no este vacia
                    System.out.println("Se ha eliminado el numero : "+ pila.pop());
                }else{
                    System.out.println("La lista esta vacia");
                }

            }
            else if(leer_usu==3){//Muestra la pila

                for(int i=0;i<pila.total;i++){ 
                    
                    System.out.print(pila.vector[i]+" ,");
                }
                System.out.println();
                System.out.println("Total de numeros : "+pila.total);

            }

            else if(leer_usu!=-1){//salir

                System.out.println("Esa opcion no es valida");
            }
        }
        System.out.println(" Hasta pronto!! ");
    }
}
