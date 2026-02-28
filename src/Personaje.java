public class Personaje {

    private String nombre;
    private int nivel;
    private int experiencia;
    private int vida;
    private boolean vivo=true;

    public Personaje() {
    }



    public Personaje(String nombre) {
        this.nombre = nombre;
        this.nivel = 1;
        this.experiencia = 0;
        this.vida = 100;
        this.vivo = vivo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    //-------------------------------------------------------------------------------

    @Override
    public String toString() {
        return ""+'\n'+
                "Informacion del personaje"+'\n'+
                "\uD808\uDE2C   Nombre= " + nombre +'\n'+
                "\uD808\uDED7   Nivel= " + nivel +'\n'+
                "\uD808\uDF6A   Experiencia= " + experiencia +'\n'+
                "\uD808\uDEFE  Vida= " + this.vida +'\n'+
                "\uD808\uDEFE\uD808\uDC00 Vivo= " + vivo+'\n'+
                "¡Buen Juego! Usuario";
    }

    public int ganarExperiencia(int exp){
        this.experiencia=(experiencia+exp);
        System.out.println("¡Felicidades acabas de ganar de experiencia!"+'\n'+
                " Ingrese a la opcion 3 para subir de nivel a su personaje al tener 50 EXP o mas");

        return experiencia;
    }

    //el usuario no interactua con este directamente, no Scanner
    public int subirNivel(){
        int a= experiencia;
        if (a>=50){
            System.out.println("¡¡Felicidades a subido de nivel!!");
            this.nivel=(nivel+1);
            experiencia=0;
        }else{
            System.out.println("No a alcanzado el nivel de experiencia necesario -> 50 EXP REQUERIDO");
        }
        return nivel;
    }

    public int recibirDanio(int rD){
        if(this.vida==0){
            System.out.println(nombre+" ya esta muerto.");
            vivo=false;
        } else if (this.vida==rD) {
            vida=0;
            System.out.println(nombre+" esta muerto.");
            vivo=false;
        } else{
            System.out.println("¡Daño recibido" +
                    "!");
            this.vida-=rD;
        }
        return this.vida;
    }

    public int curarse(int cr){
        this.vida+=cr;
        System.out.println("¡Curacion recibida!");
        return this.vida;
    }

    public String mostrarEstado(){
        return "Personaje: "+nombre+'\n'+
                "Nivel del Personaje: "+nivel+'\n'+
                "Experiencia de "+nombre+": "+experiencia+'\n'+
                "Vida: "+vida+'\n'+
                "Estado actual: "+vivo+'\n'+
                "¡Buen Juego! Usuario";
    }
}
