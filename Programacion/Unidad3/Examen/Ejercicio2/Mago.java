package Unidad3.Examen.Ejercicio2;

public class Mago {

    private String Nombre;
    private int Vida;
    private Hechizo Hechizo;

    //Constructores
    public Mago(){
        this.Vida=100;
        
    }

    public Mago(String Nombre, int Vida, Hechizo Hechizo){

        this.Nombre=Nombre;
        this.Vida=Vida;
        this.Hechizo=Hechizo;

    }

    public Mago(Mago copia){

        this.Nombre=copia.Nombre;
        this.Vida=copia.Vida;
        this.Hechizo=copia.Hechizo;


    }
    //sets and gets


    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public int getVida() {
        return Vida;
    }

    public void setVida(int vida) {
        Vida = vida;
    }

    public Hechizo getHechizo() {
        return Hechizo;
    }

    public void setHechizo(Hechizo hechizo) {
        Hechizo = hechizo;
    }


    //metodos


    public void recibirDaño(int daño){

        this.Vida = this.Vida - daño;
        if (this.Vida < 0) {//condicional para mantener el valor de vida por encima de-1
            this.Vida = 0;
        }

    

    }


    public void Imprime_Mago(){
        System.out.println("Mago: " +getNombre()+ " y su ataque es de : ");
        System.out.println("La vida del Mago es : "+getVida());
    }



    

    


    
}
