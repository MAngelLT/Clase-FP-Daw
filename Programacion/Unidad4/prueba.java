package Unidad4;

public class prueba {
    //Se crean los atributos 
    private final String [] carta; //en este vector se almacenaran el tipo de carta (A,1,2...Q,K.)
    private final String[] palo;    //En este vector se  guardaran los palos(Corazón...)
    private final String[] baraja;  //Aquie se uniran las variables anteriores creando la baraja(A de Corazon...)
    // private String[] barajaRevuelta;

    public prueba(){
        this.carta=new String []{"A","2","3","4","5","6","7","8","9","10","J","Q","K"};
        this.palo=new String[]{"Brillo","Trébol","Corazón","Corazón Negro"};
        this.baraja=new String[52];//Tamaño de la baraja
        // this.barajaRevuelta = new String[52];

    }

    public void crearBaraja(){//Metodo para uinir las cartas con sus palos
        int cont_posicion=0; //Contador que sirve para saber el indice actual

        for(int i=0;i<palo.length;i++){ //recorremos los palos

            for(int j=0;j<carta.length;j++){// por cada palo pasan las diferentes cartas
                //Se guarda las combinaciones en el vector baraja
                baraja[cont_posicion]=carta[j]+" de "+palo[i]; //se utiliza el contador pra poder elegir el indice donde guardamos la combinación
                cont_posicion++; //se aumenta el contador después de cada carta
            }
        }

    }


    // public void revolverBaraja(){ //Descartada solo intercambia dos posiciones.
    //     //Creamos un bucle que intercambien posiciones y vayan incrementando los indices cada vuelta hasta la longitud.
    //     for(int i=0; i<baraja.length;i++){

    //         String almacen_temp=null;
    //         almacen_temp=baraja[0];
    //         baraja[0]=baraja[baraja.length];
    //         baraja[baraja.length]= almacen_temp;
            
    //     }
    // }
    //   [NOTE] MIGUEL: HE REVISADO EL CONTENIDO DE LA TAREA Y NOS PIDE QUE LA MEZCLA SEA ENTRE 2 CARTAS.
    //   POR AHORA CREARE LA MEZCLA  ASÍ.
      
    //   SE VA A CREAR UN BUCLE QUE INTERCAMBIE DOS POSICIONES DEL VECTOR UN NUMERO DETERMINADO DE VECES Y CADA VEZ QUE PASA UN CICLO SE CAMBIARA UNO DE LOS INDICES DE FORMA ALEATORIA. 
   
   
   //================================ Version 1 Revolver  Baraja (con errores). No llega a todos los indices.(algunas cartas no se han movido)
    public void revolverBaraja(){
        int cont =0;
        while(cont!=104){ //dara 104 mezclas de 2 cartas (una fija en la posicion 0 y la otra en una pocision  aleatoria)

            String almacenCarta=null; //variable que almacenara la carta en la pocicion fija
            int indice_azar = (int)(Math.random() * (51 - 0 + 1)) + 0; 
            almacenCarta=baraja[0]; //almacena el indice fijo
            baraja[0]=baraja[indice_azar]; // el indice fijo cambia por el indice aleatorio
            baraja[indice_azar]=almacenCarta;   // y el indice al azar cambia por el almacenado
            cont++;
        }

    }

    //============================== Version 2 Revolver  Baraja (definitiva).

        public void revolverBaraja2(int veces){//se pide el numero de vueltas
        int cont =0;

        //El bucle while repite la cantida de veces que el bucle for baraja todas las cartas
        while(cont<veces){ //Baraja las cartas la cantidad de veces introducidas
            System.out.println("vuelta "+cont); 
            String almacenCarta=null; //variable almacen
            
            for(int i=0; i<baraja.length;i++){ //recorre la baraja 52 veces cambiando el contenido de forma más pareja
                int indice_azar = (int)(Math.random() * (51 - 0 + 1)) + 0; //variable aleatoria que se usara como indice
                almacenCarta=baraja[i]; //se almacena la inf de la pocicion actual de i.
                baraja[i]=baraja[indice_azar]; //Cambia e contenido del indice i por el aleatorio
                baraja[indice_azar]=almacenCarta; //el indice aleatorio cambia por el almacenado
                
            }
            cont++;
            
        }
       
    }


 //----------------------  Version 1 Asignar valor a la  Baraja ().

    public int valorCarta(int cartaIndice) {

    // split  corta por los espacios y se toma el primer trozo: si la carta es "A de trébol" el trozo es "A"
    String valor = baraja[cartaIndice].split(" ")[0]; // variable que almacena el el trozo de la posicion


    if (valor.equals("A")) { //comparador de String
        return 11;
    }
    else if (valor.equals("J") || valor.equals("Q") || valor.equals("K")) {
        return 10;
    }
    return Integer.parseInt(valor);   // convierte un string en un  numero entero  y regresa los numeros del "2" al "10"
}


    public void imprimirBaraja(){
        System.out.println("La baraja esta compuesta por: ");
        for(int i=0; i<baraja.length;i++){//Recorre la baraja
            System.out.println( baraja[i]);//Imprime el valor de los indices
        }

    }
    public void imprimirCarta(prueba carta){
        System.out.println("La carta es " );
    }






    public static void main(String[] args) {

        prueba baraja1=new prueba(); //se crea el objeto baraja1 
        baraja1.crearBaraja();  //se le asigna una baraja completa
        System.out.println("Baraja ordenada");
        baraja1.imprimirBaraja();//comprobamos si tiene la baraja completa
        // baraja1.revolverBaraja();
        // System.out.println("Baraja desordenada metodo 1");
        // baraja1.imprimirBaraja();

        System.out.println("Baraja desordenada metodo 2");
        baraja1.revolverBaraja2(4); 
        baraja1.imprimirBaraja();
        



        
    }
    
}
