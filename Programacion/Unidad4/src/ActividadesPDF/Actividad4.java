package ActividadesPDF;

import java.util.Scanner;

public class Actividad4 {


    public static void main(String[] args) {
        
        double []notas_almacenadas={0};
        int contador_para_indice=0;
        int contador=0;
        int media=0;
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
                System.out.print("Ingresa las notas y sales con -1 : ");
                
                
                while (leer_usu!=-1){
                    System.out.print("Ingresa una nota: ");
                    double nota_usu=leer.nextInt();leer.nextLine(); //lector de notas
                    
                    if (nota_usu>10||nota_usu<-1){

                        System.out.println("El número ingresado no es válido");
                        
                    }else{
                        //notas que van desde el -1 - 10

                        System.out.println("Nota no valida");
                        System.out.println();//Espacio
                        System.out.print("Ingresa el otra nota: ");
                        nota_usu=leer.nextInt();leer.nextLine();//lectura del numero ingresado

                        notas_almacenadas[contador_para_indice]=nota_usu;//se ingresa la nota en la posicion del contador.
                        System.out.println("Nota almacenada correctamente!!");
                        contador_para_indice++;//complemento del indice para almacenar las notas en diferentes posiciones
                    
                        contador++; //sirve para dividir en  la media
                        suma=suma+nota_usu; //parte de la media
                        if(nota_usu>=5){//notas mayores de 5
                            cantAprob++;
                        }
                        else if(nota_usu>5){
                            cantSusp++;
                        }

                        if(notaAlta>nota_usu){
                            notaAlta=nota_usu;//guarda la nota mas alta

                        }
                        else if (notaBaja< nota_usu){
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
                    }else{
                        System.out.println("No hay notas almacenadas");
                    }
                }catch(Exception e){
                    System.out.println("Error al mostrar "+ e.getMessage());
                }

            }

            else if(leer_usu==3){//calacula la media de las notas almacenadas

                try{

                    
                    media=(int)suma/contador;
                    System.out.println("Las media de las notas almacenadas son : "+media);

                    
                }catch(Exception e){
                    System.out.println("Error al dividir por 0 "+ e.getMessage());
                    System.out.println("No hay notas almacendas");
                }

            }
            
            else if(leer_usu==4){
                System.out.println("La nota más alta almacenada es : "+notaAlta);
                System.out.println("La nota más baja almacenada es : "+notaBaja);
            }

            else if(leer_usu==5){
                System.out.println("La cantidad de alumnos que han Aprobados son : "+cantAprob);
                System.out.println("La cantidad de alumnos que han Suspendido son: "+cantSusp);
            }
            else{
                System.out.print("Inngresa una de las opciones disponibles: ");
                leer_usu=leer.nextInt();leer.nextLine();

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
