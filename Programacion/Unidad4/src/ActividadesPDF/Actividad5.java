package ActividadesPDF;
public class Actividad5 {


    public static void imprimirTemperaturas(String[]localidades, double[][] temperatura){
        int cont_dias=1;
        for(int i=0;i<localidades.length;i++){//Recorrer localidades
            System.out.println("Las tempretaruaras en "+localidades[i]+ " esta semana son : ");
            for(int j=0;j<temperatura[i].length;j++){//Recorrer sus temperaturas
                System.out.print("Dia "+cont_dias+". "+temperatura[i][j]+"  |");
                cont_dias++;

            }
            System.out.println();
        }
    }

    public static void temperaturaMedia(String[]localidades, double[] temperatura){
        int suma=0;
        for(int i=0;i<localidades.length;i++){//Recorrer localidades
            System.out.println("Las tempretaruaras en "+localidades[i]+ " esta semana son : ");
            for(int j=0;j<temperatura.length;j++){//Recorrer sus temperaturas
                if(temperatura[j] )
                

            }
            System.out.println();
        }
    }


public static void main(String[] args) {
    String [] localidades={"Albox","Huércal-Overa","Vera","Pulpí"};
    
    double [][]temperatura= {
        {20, 20.5, 20,2, 20.9, 20.6, 21, 15.1 },
        {19,19.5, 19,2, 19.9, 19.6, 20.1, 16.1},
        {18,18.5, 18,2, 18.9, 18.6, 15.1, 15.6},
        {15,15.5, 15,2, 15.9, 15.6, 14.1, 12.5},

        
    };

    imprimirTemperaturas(localidades, temperatura);
    


}
    
}
