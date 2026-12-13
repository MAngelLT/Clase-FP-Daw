package Unidad4.src.ActividadesPDF;

import java.util.Scanner;

public class Actividad4 {
    
        // 1) Desarrolla un programa en Java que permita gestionar las calificaciones de 10 alumnos de una clase. Las notas
        // se almacenarán en un array de enteros. El programa deberá mostrar un menú para cada acción:
        // ● Solicitar por teclado las notas de los 10 alumnos, comprendidas entre 0 y 10.
        // ● Mostrar todas las notas almacenadas.
        // ● Calcular la nota media de la clase. Si no hay notas dará un error.
        // ● Mostrar la nota más alta y la más baja.
        // ● Indicar cuántos alumnos han aprobado y cuántos han suspendido.


    public static void main(String[] args) {
        
        int []notas_almacenadas={0,0,0,0,0,0,0,0,0,0};
        int contador_para_indice=0;
        int contador=0;
        double media=0;
        double suma=0;
        double notaAlta=0;
        double notaBaja=10;
        int cantAprob=0;
        int cantSusp=0;



        Scanner leer=new Scanner(System.in);
        
        System.out.println("1.Ingresar notas");
        System.out.println("2. Mostrar las notas almacenadas");
        System.out.println("3. Calcular la media");
        System.out.println("4. Nota más baja y más alta");
        System.out.println("5. Cantidad de aprobados y suspensos");
        System.out.println("-1. Salir");
        System.out.print("Elige una de las opciones anteriores : ");
        int leer_usu=leer.nextInt();leer.nextLine();
        
        while (leer_usu!=-1){
            
            
            if(leer_usu==1){ // ingresa las notas 
                //ponemos todo a cero por si se vuelven a ingresar
                contador_para_indice=0;
                contador=0;
                suma=0;
                notaAlta=0;
                notaBaja=10;
                cantAprob=0;
                cantSusp=0;
                
                System.out.print("Ingresa las notas y sales con -1 : ");
                
                
                while (contador_para_indice<10){
                    System.out.print("Ingresa una nota: ");
                    int nota_usu=leer.nextInt();leer.nextLine(); //lector de notas
                    
                    if (nota_usu>10||nota_usu<0){

                        System.out.println("El número ingresado no es válido");
                        
                    }else{
                        //notas que van desde el 0 - 10

                        
                        notas_almacenadas[contador_para_indice]=nota_usu;//se ingresa la nota en la posicion del contador.
                        System.out.println("Nota almacenada correctamente!!");
                        contador_para_indice++;//complemento del indice para almacenar las notas en diferentes posiciones
                    
                        contador++; //sirve para dividir en  la media
                        suma=suma+nota_usu; //parte de la media
                        if(nota_usu>=5){//notas mayores de 5
                            cantAprob++;
                        }else{ //el resto son suspensos
                            cantSusp++;
                        }

                        if(nota_usu>notaAlta){
                            notaAlta=nota_usu;//guarda la nota mas alta

                        }
                        if (nota_usu<notaBaja){
                            notaBaja=nota_usu; //guarda la nota mas baja que ingrese
                        }
                    }

                }

            }

            else if(leer_usu==2){ //Muestra las notas almacenadas

                try{

                    if (contador_para_indice!=0){

                        System.out.println("Las notas almacenadas son : ");

                        for(int i=0; i<notas_almacenadas.length;i++){
                        
                            System.out.print(notas_almacenadas[i]+" ,");
                        } 
                        System.out.println();//salto de lnea


                    }else{
                        System.out.println("No hay notas almacenadas");
                    }
                }catch(Exception e){
                    System.out.println("Error al mostrar "+ e.getMessage());
                }

            }

            else if(leer_usu==3){//calcula la media de las notas almacenadas

                if (contador!=0){
                    media=suma/contador;
                    System.out.println("Las media de las notas almacenadas son : "+media);
                }else{
                    System.out.println("Error, no hay notas almacenadas");
                }

            }
            
            else if(leer_usu==4){//Nota más baja y más alta
                if (contador!=0){  //solo si hay notas
                    System.out.println("La nota más alta almacenada es : "+notaAlta);
                    System.out.println("La nota más baja almacenada es : "+notaBaja);
                }else{
                    System.out.println("No hay notas almacenadas");
                }
            }

            else if(leer_usu==5){//Cantidad de aprobados y suspensos
                System.out.println("La cantidad de alumnos que han Aprobados son : "+cantAprob);
                System.out.println("La cantidad de alumnos que han Suspendido son: "+cantSusp);
            }
            else{
                System.out.println("Esa opción no está disponible");

            }
            System.out.println("=================================================================");
            System.out.println("1.Ingresar notas");
            System.out.println("2. Mostrar las notas almacenadas");
            System.out.println("3. Calcular la media");
            System.out.println("4. Nota más baja y más alta");
            System.out.println("5. Cantidad de aprobados y suspensos");
            System.out.println("-1. Salir");
            System.out.print("Elige una de las anteriores opciones: ");
            leer_usu=leer.nextInt();leer.nextLine();
            
            

            

        }

        System.out.println( " Hasta pronto!! ");
        
        // media=suma/contador;
        // for(i=0;i<notas_almacenadas.length;i++)
        // System.out.println("");


    }
    


}
