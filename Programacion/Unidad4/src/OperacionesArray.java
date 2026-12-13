package Unidad4.src;


public class OperacionesArray {


    public static void imprimeVector(int[] vector){
        IO.print("Vector salida: ");
        for(int i=0;i<vector.length;i++){
            System.out.print(vector[i]+", ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // //Vector original
        // int[] vector={2,3,5,7,8,2};

        // //PRÁCTICA: Copiar un vector ya existente
        // int[] copia=new int[vector.length];
        // for(int i=0;i<copia.length;i++){
        //     copia[i]=vector[i];
        // }
        // //Mostrar la copia
        // imprimeVector(copia);

        // //Práctica:Insertar un nuevo elemento en el vector
        // int[] vector2= new int[vector.length+1];
        // for(int i=0;i<vector.length;i++){
        //     vector2[i]=vector[i];
        // }
        // vector2[vector2.length-1]=6;
        // //Mostrar el vector con 1 más
        // imprimeVector(vector2);

        // //ACTIVIDAD: Quitar todas las repeticiones de un número en el vector. Por ejemplo 2
        // int contador=0;
        // int buscar=3;
        // for(int i=0;i<vector.length;i++){
        //     if(vector[i]==buscar){contador++;}
        // }
        // //Crear el nuevo vector
        // int[] vector3=new int[vector.length-contador];
        // int j=0; //Recorrer vector3
        // for(int i=0;i<vector.length;i++){
        //     if(vector[i]!=buscar){
        //         vector3[j]=vector[i];
        //         j++;
        //     }
        // }
        // imprimeVector(vector3);

        // //ACTIVIDAD: Insertar un número en una posición concreta 
        // // Ejemplo: original: {1,2,3}, insertar 4 en la posición 1, resultado:{1,4,2,3}
        // // Ejemplo: original: {1,2,3}, insertar 4 en la posición 5, resultado:{1,2,3,0,0,4}
        // //Determinar el tamaño final del vector
        // //int[] vector={2,3,5,7,8,2};
        // int tamanio=0;
        // int posicion=-1;
        // int valor=3;
        // if(posicion < 0) {System.out.println("NO SE PUEDE HACER"); return;}
        // if(posicion<vector.length){
        //     tamanio=vector.length+1;
        // }
        // if(posicion>vector.length){
        //     tamanio=posicion+1;
        // }
        // //Crear el vector concreto
        // int[] resultado=new int[tamanio];
        // //Copiar hasta la posición o al menos el vector original
        // int i;
        // for( i=0;i<vector.length && i<posicion;i++){
        //     resultado[i]=vector[i];
        // }
        // if(i==vector.length){//Me he pasado del tamaño original
        //     for(int k=vector.length+1;k<posicion;k++){
        //         resultado[k]=0;
        //     }
        //     resultado[posicion]=3;
        // }
        // if(i<vector.length){//Estoy en medio del vector donde voy a insertar
        //     resultado[i]=valor;
        //     for(int k=i;k<vector.length;k++){
        //         resultado[k+1]=vector[k];
        //     }
        // }
        // //Imprime el resultado
        // imprimeVector(resultado);


        //UTILIZANDO LA CLASE STRING

        String palabra="hola mundo";
        System.out.println(palabra.contains("m"));
        System.out.println(palabra.substring(2,7));
        String palalbra2=palabra.concat(" otra");
        System.out.println(palalbra2);
        String csv="domingo;lopez;41;Albox";
        String[] trozos=csv.split(";");
        System.out.println(trozos[0]);
    }
    
}
