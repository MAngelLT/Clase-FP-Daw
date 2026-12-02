package Unidad3.Examen.Ejercicio2;

public class Hechizo {
    private String  Nombre_hechizo;
    private int Poder;

    public Hechizo(){
        this.Poder=(int) (Math.random() * 30) + 10; // poder entre 10 y 30
    }

    public Hechizo(String Nombre_hechizo, int Poder ){
        this.Nombre_hechizo=Nombre_hechizo;
        this.Poder=Poder;

    }

    public String getNombre_hechizo() {
        return Nombre_hechizo;
    }

    public void setNombre_hechizo(String nombre_hechizo) {
        Nombre_hechizo = nombre_hechizo;
    }

    public int getPoder() {
        return Poder;
    }

    public void setPoder(int poder) {
        Poder = poder;
    }

    

    //metdos

    public void Imprimir_Hechizo(){
        System.out.println("El nombre dle hechizo es : "+ getNombre_hechizo());
        System.out.println("El poder del Hechizo es: " + getPoder());
    }


    
    
}
