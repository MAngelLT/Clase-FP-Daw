package Unidad3.Examen.Ejercicio1;


public class Principal {



    public static void main(String[] args) {
        
        Cliente c1 = new Cliente("Jorge","Herrero","12222222A");
        

        c1.Imprime_Cliente();


        Vehiculo v1=new Vehiculo("A4322233", "Peugeot",c1);
        v1.Imprimir_Vehiculo();

        Siniestro s1=new Siniestro(110,"1/1/2001",true,false);
        s1.getColision_Multiplo();
        s1.Imprimir_Siniestro();

        Poliza p1=new Poliza(110, 200);
        p1.Imprimir_Poliza();




    }
    
}
