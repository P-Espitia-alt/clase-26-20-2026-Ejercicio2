import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);
        List<Personaje> personajeList = new ArrayList<>();
        int op0;
        String nombreN;
        System.out.println("~~~~~~~~~~~~~~~~~~~~Bienvenido!~~~~~~~~~~~~~~~~~~~~");

        while (true){

            System.out.println("");
            System.out.println("");
            System.out.println("Empieza el juego!!!");
            System.out.println("Seleccione la accion"+'\n'+
                    "1. Crear un personaje"+'\n'+
                    "2. Ganar experiencia"+'\n'+
                    "3. Subir de nivel"+'\n'+
                    "4. Aplicar daño"+'\n'+
                    "5. Curar"+'\n'+
                    "6. Ver personajes"+'\n'+
                    "0. Salir");
            System.out.print("選択 ➤ ");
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
                    System.out.println("Nombre de su personaje ");
                    System.out.print("名前 ➤ ");
                    nombreN= tc.nextLine();
                    Personaje nN = new Personaje(nombreN);
                    personajeList.add(nN);
                    System.out.println("Bienvenido "+nombreN+"!"+'\n'+
                            "↓↓↓ ¡Estas son tus estadisticas! ↓↓↓");
                    System.out.println(nN.toString());
                    break;
                case 2:
                    tc.nextLine();
                    System.out.println("");
                    System.out.println("2. Ganar experiencia");
                    System.out.println("Que personaje quiere que gane experiencia?");
                    System.out.print("    ➤");
                    String np= tc.nextLine();
                    if (personajeList.isEmpty()) {
                        System.out.println("La lista de personajes esta vacia");
                        break;
                    }else {
                        for (Personaje p : personajeList) {
                            if (p.getNombre().equalsIgnoreCase(np)) {
                                System.out.println("ingrese la cantidad de experiencia");
                                System.out.print("数字 ➤ ");
                                int exp = tc.nextInt();
                                p.ganarExperiencia(exp);
                                break;
                            }
                        }
                    }
                    break;

                case 3:
                    tc.nextLine();
                    System.out.println("");
                    System.out.println("3. Subir de nivel");
                    System.out.println("Que personaje quiere que suba de nivel?");
                    System.out.print("    ➤");
                    String nb= tc.nextLine();
                    if (personajeList.isEmpty()) {
                        System.out.println("La lista de personajes esta vacia");
                        break;
                    }else {
                        for (Personaje p : personajeList){
                            if (p.getNombre().equalsIgnoreCase(nb)){
                                p.subirNivel();
                                break;
                            }
                        }
                    }
                    break;
                case 4:
                    tc.nextLine();
                    System.out.println("");
                    System.out.println("4. Aplicar daño");
                    System.out.println("A cual personaje quiere dañar?");
                    System.out.print("    ➤");
                    String nNv= tc.nextLine();
                    if (personajeList.isEmpty()) {
                        System.out.println("La lista de personajes esta vacia");
                        break;
                    }else {
                        for (Personaje p : personajeList) {
                            if (p.getNombre().equalsIgnoreCase(nNv)) {
                                System.out.println("ingrese la cantidad de daño");
                                System.out.print("数字 ➤ ");
                                int rD=tc.nextInt();
                                p.recibirDanio(rD);
                                break;
                            }
                        }
                    }
                    break;

                case 5:
                    tc.nextLine();
                    System.out.println("");
                    System.out.println("5. Curar");
                    System.out.println("A cual personaje quiere curar?");
                    System.out.print("    ➤");
                    String nCn= tc.nextLine();
                    if (personajeList.isEmpty()) {
                        System.out.println("La lista de personajes esta vacia");
                        break;
                    }else {
                        for (Personaje p : personajeList) {
                            if (p.getNombre().equalsIgnoreCase(nCn)) {
                                System.out.println("ingrese la cantidad de cura");
                                System.out.print("数字 ➤ ");
                                int cr= tc.nextInt();
                                p.curarse(cr);
                                System.out.println("Vida actualizada");
                                break;
                            }
                        }
                    }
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