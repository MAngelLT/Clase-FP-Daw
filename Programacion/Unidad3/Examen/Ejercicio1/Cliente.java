package Unidad3.Examen.Ejercicio1;

public class Cliente{
    //atributos 
    private int Cod_cliente;
    private String DNI;
    private String Apellidos;
    private String Nombre;
    private int Edad;
    private String Direccion;


    //constructores

    public Cliente(){}

    public Cliente(String Nombre,String Apellidos,String DNI ){//El constructor por parametros solo necesita esta inf para poder identificar al cliente

       this.Nombre=Nombre;
       this.Apellidos=Apellidos;
       this.DNI=DNI;


    }
    //constructor de copia
    public Cliente(Cliente copia){
        this.Nombre=copia.Nombre;
        this.Apellidos=copia.Apellidos;
        this.Cod_cliente=copia.Cod_cliente;
        this.Edad=copia.Edad;
        this.DNI=copia.DNI;
        this.Direccion=copia.Direccion;

    }

    //Setters y getters
    public int getCod_cliente() {
        return Cod_cliente;
    }

    public void setCod_cliente(int cod_cliente) {
        Cod_cliente = cod_cliente;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String dNI) {
        DNI = dNI;
    }

    public String getApellidos() {
        return Apellidos;
    }

    public void setApellidos(String apellidos) {
        Apellidos = apellidos;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public int getEdad() {
        return Edad;
    }

    public void setEdad(int edad) {
        Edad = edad;
    }

    public String getDireccion() {
        return Direccion;
    }

    public void setDireccion(String direccion) {
        Direccion = direccion;
    }


    // metodo que imprime 

    public void Imprime_Cliente(){
        
        System.out.println(" Informacion del cliente ");

        System.out.println("Cliente: "+this.Nombre+" "+this.Apellidos);
        System.out.println("Código: "+ this.Cod_cliente);
        System.out.println("DNI: " + this.DNI );
        System.out.println("Ciudad: "+this.Direccion);
        System.out.println("Edad: "+ this.Edad);
        System.out.println("-----------------------------------------------------------");
    }
   

    


}