

enum Tipo{
    Caballero, Mago, Orco

}
public class Personaje {




    //atributos 
    private String nombre;
    private int vida;
    private Tipo tipo;
    private int ataque;
    private int defensa;

    //Constructores

    public Personaje(){
        
        
    }

    public Personaje(String nombre,int vida, Tipo tipo, int ataque, int defensa){
        this.nombre=nombre;
        this.vida=vida;
        this.tipo=tipo;
        this.ataque=ataque;
        this.defensa=defensa;
    }
    //constructor copia
    public Personaje(Personaje copia){
        this.nombre=copia.nombre;
        this.vida=copia.vida;
        this.tipo=copia.tipo;
        this.ataque=copia.ataque;
        this.defensa=copia.defensa;
    }

    //Getters y Setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    //Métodos 
    public void atacar(Personaje enemigo){//ingresa al enemigo que atacará 
        int danio=this.ataque-enemigo.getDefensa();// daño real que recibe el enemigo al pasar por su defensa
        if(danio>0){//si la defensa supera la armadura
            enemigo.setVida(enemigo.getVida()-danio);//le resta vida
        }

    }

    public boolean estaVivo(){
        if (vida<=0){ //si la vida es 0 o menos no esta vivo
            return false;
        }else{
            return true;
        }

        
    }

    public void ImprimirInf(){
        System.out.println(nombre + " ( tipo: " + tipo + ") vida: " + vida + " ataque: " + ataque + " defensa: " + defensa);
    }

    
}
