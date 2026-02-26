import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);
        int jugar=0, op0;
        String nombreN;

        System.out.println("Bienvenido a '85 Game's"+'\n'+
                "Si quiere jugar debe crear un personaje");

        System.out.print("Nombre de su personaje: ");
        nombreN= tc.nextLine();
        Personaje nN = new Personaje(nombreN);

        System.out.println("Bienvenido "+nombreN+"!"+'\n'+
                "Estas son tus estadisticas:");
        System.out.println(nN);
        System.out.println("Empieza el juego!!!");
        while (true){
            System.out.println("Seleccione la accion"+'\n'+
                    "1.Ganar experiencia"+'\n'+
                    "2. Subir de nivel"+'\n'+
                    "3. Aplicar daño"+'\n'+
                    "4. Curar"+'\n'+
                    "0. Salir");
            op0=tc.nextInt();
            if (op0==0){
                System.out.println("Recibido usuario, vuelva pronto");
                break;
            }
            switch (op0){
                case 1:
                    System.out.println("1.Ganar experiencia");
                    System.out.println(nN.ganarExperiencia());
                    System.out.println(nN);
                    break;
                case 2:
                    System.out.println("2. Subir de nivel");
                    System.out.println(nN.subirNivel());
                    System.out.println(nN);
                    break;
                case 3:
                    System.out.println("3. Aplicar daño");
                    System.out.println(nN.recibirDanio());
                    System.out.println(nN);

                    break;
                case 4:
                    System.out.println("4. Curar");
                    System.out.println(nN.curarse());
                    System.out.println(nN);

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