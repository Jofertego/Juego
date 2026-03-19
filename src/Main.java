import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner Usuario = new Scanner(System.in);
        int num=0,vida=10,User=0,puntaje=0, juego=0;
        while (juego==0){
            System.out.println("Se presentara a continuacion un juego, en el cual tiene 10 vidas, se le dara un numero aleatorio y segun el numero que sale gana puntos, gana vidas o pierde vidas. Lea las reglas antes de empezar.");
            if (vida==0){
                System.out.println("Ha perdido todas sus vidas, You lose 👎");
                juego=juego+1;}
            else if (puntaje>=100){
                System.out.println("El jugador ha completado el puntaje requerido, ha ganado 🏆");
                juego=juego+1;}
        System.out.println("""
                Escoja una opcion:
                1.Jugar
                2.Puntaje y vidas
                3.Reglas
                4.Finalizar
                """);
        User= Usuario.nextInt();
        switch (User) {
            case 1:
                System.out.println("El juego ha iniciado");
                num = (int) ((Math.random() * (6 - 1 + 1)) + 1);
                if (num == 1) {
                    System.out.println("Salio el numero " + num + ", pierde tres vidas ☠️☠️☠️");
                    vida = vida - 3;
                }
                if (num == 2) {
                    System.out.println("Salio el numero " + num + ", pierde dos vidas ☠️☠️");
                    vida = vida - 2;
                }
                if (num == 3) {
                    System.out.println("Salio el numero " + num + ", pierde una vida ☠️");
                    vida = vida - 1;
                }
                if (num == 4) {
                    System.out.println("Salio el numero " + num + ", no ocurre nada");
                }
                if (num == 5) {
                    System.out.println("Salio el numero " + num + ", gana dos vidas ❤️❤️");
                    vida = vida + 2;
                }
                if (num == 6) {
                    System.out.println("Salio el numero " + num + ", gana 3 vidas y 10 puntos ❤️❤️❤️🥳");
                    vida = vida + 3;
                    puntaje = puntaje + 10;
                    break;
                }
            case 2:
                System.out.println("El jugador tiene " + vida + " vida/s y " + puntaje + " puntos.");
                break;
                case 3:
                System.out.println("""
                        Reglas:
                        El jugador gana cuando el puntaje llegue a 100.
                        El jugador pierde cuando las vidas llegue a 0.
                        Si le sale uno de los siguientes numeros ocurrira lo siguiente:
                        1.El jugador pierde 3 vidas.
                        2.El jugador pierde 2 vidas.
                        3.El jugador pierde 1 vida.
                        4.No ocurre nada
                        5.El jugador gana 2 vidas.
                        6.El jugador gana 3 vidas y 10 puntos.
                        """);
                    break;
            case 4:
                juego = juego + 1;
                System.out.println("El juego ha acabado con "+vida+" vidas y "+puntaje+" puntos.");
                break;
        }
        }
    }
}