package Unidad3.Examen.Ejercicio2;

import java.util.Scanner;

public class Juego {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Ingresa el nombre del mago");
        String leer_usu= sc.next();sc.nextLine();

        Hechizo h1 =new Hechizo("Bola de Fuego", 200);
        Mago m1=new Mago(leer_usu, 100, h1);
        

        Mago m2=new Mago(m1){};






         // Creamos la varible turno para decidir quien empieza
        int turno = (int) (Math.random() * 2) + 1;

        while (m1.getVida()>0 && m2.getVida()>0) {
            if (turno == 1) {
                m2.recibirDaño(m1.getHechizo().getPoder());
                System.out.println(m1.getNombre() + " ataca. Vida de " + m2.getNombre() + ": " + m2.getVida());
                turno = 2;
            } else {
                m1.recibirDaño(m2.getHechizo().getPoder());
                System.out.println(m2.getNombre() + " ataca. Vida de " + m1.getNombre() + ": " + m1.getVida());
                turno = 1;
            }

        }

         System.out.println("------------------------");
        if (m1.getVida()==0) {
            System.out.println("Gana " + m2.getNombre() + " con " + m2.getVida() + " de vida");
        
        }
        else {
            
            System.out.println("Gana " + m1.getNombre() + " con " + m1.getVida() + " de vida");
           
        }


    }

        




        





    
    
}
