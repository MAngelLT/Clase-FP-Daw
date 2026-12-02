package Unidad3.Examen.Ejercicio1;

public class Poliza {
    private int Cod_Poliza;
    private int Precio;
    private String Caracteristicas;



    //constructores

    public Poliza(){}


    public Poliza (int Cod_Poliza, int Precio){
        this.Cod_Poliza=Cod_Poliza;
        this.Precio=Precio;
    }

    public Poliza(Poliza copia){
        this.Cod_Poliza=copia.Cod_Poliza;
        this.Precio=copia.Precio;
        this.Caracteristicas=copia.Caracteristicas;

    }

    




    public int getCod_Poliza() {
        return Cod_Poliza;
    }


    public void setCod_Poliza(int cod_Poliza) {
        Cod_Poliza = cod_Poliza;
    }


    public int getPrecio() {
        return Precio;
    }


    public void setPrecio(int precio) {
        Precio = precio;
    }


    public String getCaracteristicas() {
        return Caracteristicas;
    }


    public void setCaracteristicas(String caracteristicas) {
        Caracteristicas = caracteristicas;
    }

        //metodo para imprimir

    public void Imprimir_Poliza(){
        System.out.println("Informacion de la Poliza");
        System.out.println("Precio: "+this.Precio);
        System.out.println("Código: "+ this.Cod_Poliza);
        System.out.println("Caracteristicas: " + this.Caracteristicas );
        
        System.out.println("-----------------------------------------------------------");
    
    }
    
}
