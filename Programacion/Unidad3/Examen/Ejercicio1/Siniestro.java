package Unidad3.Examen.Ejercicio1;

public class Siniestro{

    private int Cod_Siniestro;
    private String Fecha;
    private Boolean Colision_Multiplo;// use boolean por que solo puede haber una respuesta Si o NO
    private Boolean Adelantamiento_indebido;
    private Boolean Exceso_Velocidad;


    //Constructores

    public Siniestro(){}

    public Siniestro(int Cod_Siniestro,String Fecha,Boolean Adelantamiento_indebido, Boolean Exceso_Velocidad){
        
        this.Cod_Siniestro=Cod_Siniestro;
        this.Fecha=Fecha;
        this.Adelantamiento_indebido=Adelantamiento_indebido;
        this.Exceso_Velocidad=Exceso_Velocidad;


    }

    public Siniestro(Siniestro copia){
        this.Cod_Siniestro=copia.Cod_Siniestro;
        this.Fecha=copia.Fecha;
        this.Adelantamiento_indebido=copia.Adelantamiento_indebido;
        this.Exceso_Velocidad=copia.Exceso_Velocidad;


    }

    


    public int getCod_Siniestro() {
        return Cod_Siniestro;
    }

    public void setCod_Siniestro(int cod_Siniestro) {
        Cod_Siniestro = cod_Siniestro;
    }

    public String getFecha() {
        return Fecha;
    }

    public void setFecha(String fecha) {
        Fecha = fecha;
    }

    public Boolean getColision_Multiplo() {
        return Colision_Multiplo;
    }

    public void setColision_Multiplo(Boolean colision_Multiplo) {
        Colision_Multiplo = colision_Multiplo;
    }

    public Boolean getAdelantamiento_indebido() {
        return Adelantamiento_indebido;
    }

    public void setAdelantamiento_indebido(Boolean adelantamiento_indebido) {
        Adelantamiento_indebido = adelantamiento_indebido;
    }

    public Boolean getExceso_Velocidad() {
        return Exceso_Velocidad;
    }

    public void setExceso_Velocidad(Boolean exceso_Velocidad) {
        Exceso_Velocidad = exceso_Velocidad;
    }

    public void Imprimir_Siniestro(){
        System.out.println("Informacion del Siniestro");
        System.out.println("Fecha: "+this.Fecha+" ");
        System.out.println("Código: "+ this.Cod_Siniestro);
        System.out.println("Adelantamiento indeido?: " + this.Adelantamiento_indebido );
        System.out.println("Exceso de velocidad: "+this.Exceso_Velocidad);
        System.out.println("-----------------------------------------------------------");
    
    }
}