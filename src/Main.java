import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);
        List<Personaje> personajeList = new ArrayList<>();
        Personaje nN = new Personaje();
        int op0, op1;
        String nombreN;
        Personaje prs1=null;



        System.out.println("~~~~~~~~~~~~~~~~~~~~Bienvenido!~~~~~~~~~~~~~~~~~~~~");


        while (true){

            System.out.println("");
            System.out.println("");
            System.out.println("Empieza el juego!!!");
            System.out.println("Seleccione la accion"+'\n'+
                    "1. Crear un personaje"+'\n'+
                    "2.Ganar experiencia"+'\n'+
                    "3. Subir de nivel"+'\n'+
                    "4. Aplicar daño"+'\n'+
                    "5. Curar"+'\n'+
                    "6. Ver personajes"+'\n'+
                    "0. Salir");
            op0=tc.nextInt();
            if (op0==0){
                System.out.println("Recibido usuario, vuelva pronto");
                break;
            }
            switch (op0){
                case 1:
                    tc.nextLine();
                    System.out.println("");
                    System.out.println("1. Crear personaje");
                    System.out.print("Nombre de su personaje: ");
                    nombreN= tc.nextLine();
                    personajeList.add(nN);
                    System.out.println("Bienvenido "+nombreN+"!"+'\n'+
                            "↓↓↓ ¡Estas son tus estadisticas! ↓↓↓");
                    System.out.println(nN.toString());
                case 2:
                    System.out.println("");
                    System.out.println("2.Ganar experiencia");
                    System.out.println("que personaje quiere que gane experiencia?");
                    String nb= tc.nextLine();
                    for (Personaje p : personajeList){
                        if (p.getNombre().equalsIgnoreCase(nb)){
                            System.out.println("ingrese la cantidad");
                            int exp = tc.nextInt();
                            System.out.println(nN);
                            p.ganarExperiencia(exp);
                        }
                    }

                    break;
                case 3:
                    System.out.println("");
                    System.out.println("3. Subir de nivel");
                    System.out.println(nN.subirNivel());
                    System.out.println(nN);
                    break;
                case 4:
                    System.out.println("");
                    System.out.println("4. Aplicar daño");
                    int rD=tc.nextInt();
                    System.out.println(nN.recibirDanio(rD));
                    System.out.println(nN);

                    break;
                case 5:
                    System.out.println("");
                    System.out.println("5. Curar");
                    int cr= tc.nextInt();
                    System.out.println(nN.curarse(cr));
                    System.out.println(nN);
                    System.out.println(nN.getVida());

                    break;
                case 6:
                    System.out.println("");
                    System.out.println("6. Ver personajes");
                    for (Personaje p : personajeList){
                        System.out.println(p);
                    }
                    break;
                default:
                    System.out.println("Opcion incorrecta");
                    break;

            }
        }


    }
}
//Ejercicio 2
//