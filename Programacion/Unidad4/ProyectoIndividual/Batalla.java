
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
        humano[0].setAtaque(14);
        humano[0].setDefensa(20);

        humano[1]=new Personaje("Grid",100,Tipo.Caballero,16,20);
        humano[2]=new Personaje("Braham",70,Tipo.Mago,40,10);
        humano[3]=new Personaje("Mago2",100,Tipo.Mago,46,10);
        humano[4]=new Personaje("Krauel",150,Tipo.Caballero,25,15);
        humano[5]=new Personaje("Cris",100,Tipo.Caballero,15,10);


        //Lista de Orcos
        orco= new Personaje[3];
        //se añade el primer orco
        
        orco[0]= new Personaje("Orco Jefe", 300, Tipo.Orco,40,30);
        orco[1]= new Personaje("Orco esbirro", 250, Tipo.Orco,30,15);
        orco[2]= new Personaje("Orco esbirro2", 250, Tipo.Orco,30,15);

    }
    //metodos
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
        int indAleatoriohumano=(int)(Math.random()*humano.length);//tiene un maximo depociciones que tiene el vector
        int indAleatorioOrco=(int)(Math.random()*orco.length);
        



        // La batalla sigue hasta que una lista este vacia(no queden oponentes)
        while (humano.length > 0 && orco.length > 0) {
            int turnoaleatorio=(int) (Math.random()*2); //solo puede salir 0 o 1

            // Variables de los dos que pelean ahora
            Personaje h1 = humano[indAleatoriohumano];
            Personaje o1 = orco[indAleatorioOrco];
            System.out.println("Combate: " + h1.getNombre() + " VS " + o1.getNombre());
            System.out.println();//salto
            
            // El combate sigue mientras los dos estén vivos
            while (h1.estaVivo() && o1.estaVivo()) {
                // Al ser al azar no pelean por turnos 
                if (turnoaleatorio==0) {//si el turno es 0 ataca el humano
                    h1.atacar(o1);
                } else {//sino el orco
                    o1.atacar(h1);
                }
            }
            if(h1.estaVivo()){
                System.out.print("El ganador es:");
                h1.ImprimirInf();//imprime la inf si h1 esta vivo
                //añadir el metodo que elimina al orco
            }else{
                System.out.print("El ganador es:");
                o1.ImprimirInf();
                //añadir el metodo que elimina al humano
            }
            


        }
    }
    
    // TODO: Para eliminar un personaje  del vector  creo una nueva lista mas pequeña donde se almacena los que siguen vivos
    // for y si no esta vacio se copia en la posicion. 
    // Falta crear un metodo para eliminar a los que pierden añadiendolo a otra lista(perdedores)

    public void EliminaPerdedor(){
        int cont_indice=0;
        Personaje[] perdedores=new Personaje[humano.length+orco.length];
        for(int i=0;i<humano.length;i++){

        
            if(humano[i].getVida()==0){//Si uno de los humanos tiene vida 0
                cont_indice++;
                perdedores[cont_indice]=humano[i]; // guarda el perdedor en otro vector
                
            }

            //revisarlo!!!!

            if(humano[i]==null){ //si hay un indice vacio

                for(int j=0; j<humano.length;j++){//recorre la lista de nuevo
                    humano[i+1]=humano[i-1];// el que esta a la izq de de null se mueve donde esta null
                        
                }

                humano[humano.length]=humano[humano.length-1];//se reduce el vector en uno y evita que el condicional 

            }
            
        }   
    }
    // ver si crear otra lista para los vencedores(registro?) o llamar a la lista resultante de la pelea
    public static void main(String[] args) {
        
        Batalla b1=new Batalla();

        b1.crearListaPersonajes();
        b1.mostrarLista();
        // b1.IniciarBatalla();


        
        
    }
}
