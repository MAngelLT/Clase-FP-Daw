
public class Batalla {

    // atributos
    private Personaje humano[];
    private Personaje orco[];

    //Constructor por defecto 

    public Batalla(){

    }

    //getters y setters
    
    public Personaje[] getHumano() {
        return humano;
    }



    public void setHumano(Personaje[] humano) {
        this.humano = humano;
    }



    public Personaje[] getOrco() {
        return orco;
    }



    public void setOrco(Personaje[] orco) {
        this.orco = orco;
    }


    //metodos

    public void crearListaPersonajes(){
        //vector dinamico
        humano = new Personaje[6];// le damos la cantidad de valores que guarda y el tipo de contenido que almacenará
        //se crea el primer personaje de la posicion 0
        humano[0]= new Personaje();
        humano[0].setNombre("Arthur");
        humano[0].setVida(100);
        humano[0].setTipo(Tipo.Caballero);
        humano[0].setAtaque(44);
        humano[0].setDefensa(20);

        humano[1]=new Personaje("Grid",100,Tipo.Caballero,36,20);
        humano[2]=new Personaje("Braham",70,Tipo.Mago,90,10);
        humano[3]=new Personaje("Mago2",70,Tipo.Mago,86,10);
        humano[4]=new Personaje("Krauel",150,Tipo.Caballero,45,15);
        humano[5]=new Personaje("Cris",100,Tipo.Caballero,65,10);


        //Lista de Orcos
        orco= new Personaje[3];
        //se añade el primer orco
        
        orco[0]= new Personaje("Orco Jefe", 300, Tipo.Orco,60,30);
        orco[1]= new Personaje("Orco esbirro", 250, Tipo.Orco,30,15);
        orco[2]= new Personaje("Orco esbirro2", 250, Tipo.Orco,30,15);

    }


    public void mostrarLista(){
        System.out.println("Los personajes de esta lista son:");

        System.out.println("-------------Humanos------------" );
        for(int i=0;i<humano.length;i++){ //recorremos el vector de Personajes 

            // Usamos un metodo de la clase Personaje para mostrar el contenido dentro del Personaje en i
            humano[i].ImprimirInf();  
        }

        System.out.println("-------------Orcos------------");
        for (int i = 0; i < orco.length; i++) {
            orco[i].ImprimirInf();
        }
        
    }

    public void IniciarBatalla(){
        //Creamos un indice para elegir al luchador aleatorio de cada lista
        int indAleatoriohumano;
        int indAleatorioOrco;
        int turnoaleatorio;
        Personaje h1 =null;
        Personaje o1 =null;
        

        // La batalla continua hasta que una lista este vacia(no queden oponentes)
        while (humano.length > 0 && orco.length > 0) {
            //se crea un valor aleatorio que funcionara como indice
            indAleatorioOrco=(int)(Math.random()*orco.length);//tiene un maximo de posiciones que tiene el vector
            indAleatoriohumano=(int)(Math.random()*humano.length);//tiene un maximo de posiciones que tiene el vector
            
            //Condicional para que el sobreviviente siga peleando y ademas buscar un indice con la nueva lista (más pequeña) de peleadores(sin el perdedor anterior)
            if(h1==null || h1.estaVivo()==false){
                // Se añade un valor aleatorio a humano
                h1 = humano[indAleatoriohumano];
            }if(o1==null|| o1.estaVivo()==false){
                // Se añade un valor aleatorio a orco
                o1 = orco[indAleatorioOrco];
            }
            
            System.out.println("===================================================================");
            System.out.println("Combate: " + h1.getNombre() + " VS " + o1.getNombre());
            System.out.println();//salto
            
            // El combate sigue mientras los dos estén vivos
            while (h1.estaVivo() && o1.estaVivo()) {
                turnoaleatorio=(int) (Math.random()*2); //esta dentro del while para evitar que solo ataque un lado

                // Al ser al azar no pelean por turnos 
                if (turnoaleatorio==0) {//si el turno es 0 ataca el humano
                    h1.atacar(o1);
                } else {//sino el orco
                    o1.atacar(h1);
                }
            }

            //Revision del Ganador
            if(h1.estaVivo()){
                System.out.print("El ganador es:");
                h1.ImprimirInf();//imprime la inf si h1 esta vivo
                //Si el humano gana se elimina al orco de la lista
                orco= eliminarPerdedor(orco, o1); //la lista devuelta se guarda en orco
            }else{
                System.out.print("El ganador es:");
                o1.ImprimirInf();
                System.out.println("===================================================================");
                System.out.println();//salto de linea 
                //Si el orco gana se elimina al humano de la lista
                humano= eliminarPerdedor(humano, h1);//la lista devuelta se guarda en humano
            }   
        }

        //Después de que una de las listas este vacia

        //Se declara ganador al grupo sobreviviente
        if (humano.length==0){
            System.out.println("--------------------------------------------------------");
            System.out.println("");
            System.out.println("Los ganadores son.... ¡¡LOS ORCOS!!");
            System.out.println("");
            mostrarVencedor();
            System.out.println("--------------------------------------------------------");
        }
        if(orco.length==0){
             System.out.println("--------------------------------------------------------");
            System.out.println("");
            System.out.println("Los ganadores son ¡¡LOS HUMANOS!!");
            System.out.println("");
            mostrarVencedor();
            System.out.println("--------------------------------------------------------");
        }
        
    }
    

        // Método para eliminar al perdedor
        // Recibe la lista y el personaje que perdió, y devuelve una lista nueva sin él
    public Personaje[] eliminarPerdedor(Personaje[] lista, Personaje perdedor) {

        // Se crea lista de supervivientes tiene una posición menos para guardar a los restantes
        Personaje[] supervivientes = new Personaje[lista.length - 1];

        int indiceCopia = 0; // posición donde vamos guardando en la lista nueva

        for (int i = 0; i < lista.length; i++) {//Recorre la lista del perdedor
            // Condicional para copiar a todos menos al perdedor
            if (lista[i] != perdedor) {
                supervivientes[indiceCopia] = lista[i];
                indiceCopia++; //indica el indice donde se va a copiar uno a uno de los personajes de la lista
            }
        }

        return supervivientes; // Devuelve la lista sin el perdedor
    }

    public void mostrarVencedor(){
        System.out.println("Los ganadores sobrevivientes son:");
        if(orco.length==0){

            System.out.println("-------------Humanos------------" );
            for(int i=0;i<humano.length;i++){ //recorremos el vector de Personajes 

                // Usamos un metodo de la clase Personaje para mostrar el contenido dentro del Personaje en i
                humano[i].ImprimirInf();  
            }
        }
        if(humano.length==0){
            System.out.println("-------------Orcos------------");
            for (int i = 0; i < orco.length; i++) {
                orco[i].ImprimirInf();
            }
        }
            
    }
    public static void main(String[] args) {
        
        Batalla b1=new Batalla();//Donde pelean

        b1.crearListaPersonajes();//Se crean los participantes
        b1.mostrarLista();//Se muestra la lista de todos los participantes de la lucha
        b1.IniciarBatalla();//Inicia la batalla


        
        
    }
}
