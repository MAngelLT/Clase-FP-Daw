package Unidad4.src.ActividadesPDF;

public class Actividad1 {

    //Actividad: Realiza una función que busca un número en un array e indica dónde
    // está o devuelve -1. Haz una variante para que con {4,5,3,7,5} sólo indique la
    // primera aparición


    public static int buscaNumeroEnVectorFor(int[]num,int numero){
        int ubicacion=-1;
        for(int i=0;i<num.length;i++ ){
            if (num[i]==numero) ubicacion=i;
        

        }
        return ubicacion;

    }

    //variante  imprime numeros hasta el que te indican
    public static int buscaNumeroEnVectorWhile(int[]num,int numero){
        int encontrado=-1;
        boolean salida=false;

        int i=0;//contador que indicara la posicion del numro en el vexctor


        while (! salida && i<num.length){
            if (num[i]==numero){
                encontrado=i;
                salida=true;
                
            }
            i++;
        }
        return  encontrado;     
    }


   
   
    public static void main(String[] args) {
        int[] num={4, 5, 3, 7, 5};

        System.out.println(buscaNumeroEnVectorFor(num,4));
        System.out.println(buscaNumeroEnVectorWhile(num, 7));




        
    }

    





    


    
}
