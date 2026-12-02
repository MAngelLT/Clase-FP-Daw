public class Clase_MatrizDinamica {

    public static void main(String[] args) {
        

        //Memoria dinamica(vectores)
        int[] vector=new int[10];   //vector tipo Int

        for(int i =0; i<vector.length;i++){
            System.out.print(vector[i]+", ");
        }
        System.out.println();


        //Hacemos un vector de personas
        Persona[] vector_persona=new Persona[10];   //vector tipo Persona
        
        Persona p=new Persona("Miguel", 67);
        vector_persona[3]=p;

        for(int i =0; i<vector_persona.length;i++){
            if(vector_persona[i]!=null){
                System.out.print(vector_persona[i].getNombre());// si se usa sin el get te da la direccio ndonde se almacena
            }    
        }
        System.out.println();







        



        
    }
    
}
