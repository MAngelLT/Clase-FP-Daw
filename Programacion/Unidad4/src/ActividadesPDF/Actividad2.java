package Unidad4.src.ActividadesPDF;

import java.util.Scanner;

public class Actividad2 {

    // Actividad: Realiza un programa que muestra tu horario y qué clases tienes hoy
    // según el día de la semana





    public static void main(String[] args) {
        

        String[][] HorarioSemanal={
            {"Lunes","Martes","Miercole","Jueves","Viernes"},
            {"L-materia1","M-materia1","X-materia1","J-materia1","V-materia1",},
            {"L-materia2","M-materia2","X-materia2","J-materia2","V-materia2",},
            {"L-materia3","M-materia3","X-materia3","J-materia3","V-materia3",},
            {"L-materia4","M-materia4","X-materia4","J-materia4","V-materia4",},
            {"L-materia5","M-materia5","X-materia5","J-materia5","V-materia5",},


        };

        imprimeHorario(HorarioSemanal);
    }



    public static void imprimeHorario(String[][]horario){
        //Scanner Dia de la Semana
        Scanner leer=new Scanner(System.in);
        System.out.println("¿Qué día quieres ver?");
        System.out.println("(0=Lunes, 1=Martes, 2=Miércoles, 3=Jueves, 4=Viernes)");
        int dia=leer.nextInt();leer.nextLine();
        

        
        String [] salida={"00","0","0","0","0","0"};//nueva matriz para el resultado
        if(dia==0){
            System.out.println("Las asignaturas del dia "+ horario[0][0]+"son:");
            for(int i=0; i<horario.length;i++){//recorre las filas

                for(int j=0; j<horario.length;j++){// el contenido de cada fila

                    salida[i]=horario[i][0];

                }

            }
            for(int i=0;i<salida.length;i++){
                System.out.print(salida[i]);
            }
            
        }else if(dia==1){
            System.out.println("Las asignaturas del dia "+ horario[0][1]+"son:");
            for(int i=0; i<horario.length;i++){//recorre las filas

                for(int j=0; j<horario.length;j++){// el contenido de cada fila

                    salida[i]=horario[i][1];

                }

            }
            for(int i=0;i<salida.length;i++){
                System.out.print(salida[i]);
            }
            
        }else if(dia==2){
            System.out.println("Las asignaturas del dia "+ horario[0][2]+"son:");
            for(int i=0; i<horario.length;i++){//recorre las filas

                for(int j=0; j<horario.length;j++){// el contenido de cada fila

                    salida[i]=horario[i][2];

                }

            }
            for(int i=0;i<salida.length;i++){
                System.out.print(salida[i]);
            }
            
        }else if(dia==3){
            System.out.println("Las asignaturas del dia "+ horario[0][3]+"son:");
            for(int i=0; i<horario.length;i++){//recorre las filas

                for(int j=0; j<horario.length;j++){// el contenido de cada fila

                    salida[i]=horario[i][3];

                }

            }
            for(int i=0;i<salida.length;i++){
                System.out.print(salida[i]);
            }
            
        }else if(dia==4){
            System.out.println("Las asignaturas del dia "+ horario[0][4]+"son:");
            for(int i=0; i<horario.length;i++){//recorre las filas

                for(int j=0; j<horario.length;j++){// el contenido de cada fila

                    salida[i]=horario[i][4];

                }

            }
            for(int i=0;i<salida.length;i++){
                System.out.print(salida[i]);
            }
            
        }else{
            System.out.println("Has introducido un numero invalido");
        }

        // //version mejorada
        // //Usar el dia como indice elimina un bucle for y usando un solo bucle se puede imprimir todos los dias
        // //En el bucle for se reduce las lineas en 1 , lo que nos da el espacio suficiente para poder imprimir el contenido del vector y evitamos repetir el dia de la semana(lunes...)
  
        

        // // if (dia >= 0 && dia < horario[0].length) {
            

        // //     for (int i = 1; i < horario.length; i++) {
        // //         salida[i - 1] = horario[i][dia];
        // //     }

        // //     System.out.println("Las asignaturas del dia  " + horario[0][dia] + " son:");
        // //     for (int i = 0; i < salida.length; i++) {
        // //         System.out.println(salida[i]);
        // //     }
        // // } else {
        // //     System.out.println("Has introducido un número invalido");
        // // }
        
    }
    
}
