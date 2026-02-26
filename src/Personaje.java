public class Personaje {

    private String nombre;
    private int nivel=1;
    private int experiencia=0;
    private int vida=100;
    private boolean vivo=true;

    public Personaje() {
    }

    public Personaje(String nombre) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.experiencia = experiencia;
        this.vida = vida;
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
        return "Informacion del personaje"+'\n'+
                "nombre='" + nombre +'\n'+
                ", nivel=" + nivel +'\n'+
                ", experiencia=" + experiencia +'\n'+
                ", vida=" + vida +'\n'+
                ", vivo=" + vivo;
    }

    public int ganarExperiencia(){
        System.out.println("↓↓↓ Felicidades acabas de ganar de experiencia ↓↓↓");
        this.experiencia=(experiencia+25);
        return experiencia;
    }

    public int subirNivel(){
        int a= experiencia;
        if (a==50){
            System.out.println("Felicidades a subido de nivel!!"+ '\'' +
                    "↓↓↓ Su nuevo nivel es ↓↓↓");
            this.nivel=(nivel+1);
            experiencia=0;
        }else{
            System.out.println("No a alcanzado el nivel de experiencia necesario"+'\n'+
                    "↓↓↓ Su nivel actual es ↓↓↓");
        }
        return nivel;
    }

    public int recibirDanio(){
        if(vida==0){
            System.out.println(nombre+" esta muerto.");
            vivo=false;
        }else{
            System.out.println("Daño recibidoo!!"+ '\'' +
                    "nuevo nivel de vida ↓↓↓");
            this.vida=(vida-15);
        }
        return vida;
    }

    public int curarse(){
        int cura=20;
        this.vida=(vida+cura);
        System.out.println("Curacion recibida, nivel de vida ↓↓↓ ");
        return vida;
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
