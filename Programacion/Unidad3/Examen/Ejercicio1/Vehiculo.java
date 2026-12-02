package Unidad3.Examen.Ejercicio1;
public class Vehiculo {
    //Atributos
    private String Matricula;
    private String Modelo;
    private int Cod_Vehiculo;
    private Cliente Cliente;
    private Poliza Poliza;



    // Constructores

    public Vehiculo(){}

    public Vehiculo(String matricula, String Modelo, Cliente Cliente){
        this.Matricula=Matricula;
        this.Modelo=Modelo;
        this.Cliente=Cliente;
        this.Poliza=Poliza;
    }

    //constructor de copia
    public Vehiculo(Vehiculo copia){
        this.Poliza=copia.Poliza;
        this.Matricula=copia.Matricula;
        this.Modelo=copia.Modelo;
        this.Cod_Vehiculo=copia.Cod_Vehiculo;
    }

    //get and set 

    public String getMatricula() {
        return Matricula;
    }

    public void setMatricula(String matricula) {
        Matricula = matricula;
    }

    public String getModelo() {
        return Modelo;
    }

    public void setModelo(String modelo) {
        Modelo = modelo;
    }

    public int getCod_Vehiculo() {
        return Cod_Vehiculo;
    }

    public void setCod_Vehiculo(int cod_Vehiculo) {
        Cod_Vehiculo = cod_Vehiculo;
    }

    public Cliente getCliente() {
        return Cliente;
    }

    public void setCliente(Cliente cliente) {
        Cliente = cliente;
    }
      public Poliza getPoliza() {
        return Poliza;
    }

    public void setPoliza(Poliza poliza) {
        Poliza = poliza;
    }
    
    



    public void Imprimir_Vehiculo(){

        System.out.println("Informacion del vehiculo");
        System.out.println("Modelo: "+this.Modelo+" ");
        System.out.println("Código: "+ this.Cod_Vehiculo);
        System.out.println("Matricula: " + this.Matricula );
        System.out.println("Cliente: "+this.Cliente);
         System.out.println("Poliza: "+this.Poliza);
        System.out.println("-----------------------------------------------------------");
    }

  


    

    
}
