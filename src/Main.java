import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)  throws InterruptedException { //Definimos la base del menu antes de empezar con las opciones
        Scanner sc = new Scanner(System.in);
        String[] emojis  = {"🐶", "🐱", "🦁", "🐼", "🐸"};
        String[] nombres  = {"Doggy", "Kitty", "Lion", "Po", "Froggy"};
        Random random = new Random();
        boolean seguirJugando = true;
        int anterior = -1; // Para que la nueva mascota no sea igual que la anterior

        // Bucle de partidas: cada vuelta es una mascota nueva
        while (seguirJugando) {
            int i = random.nextInt(emojis.length);
            while (i == anterior) { // Si sale la misma que antes, vuelvo a tirar
                i = random.nextInt(emojis.length);
            }
            anterior = i;
            String mascota = emojis[i];
            String apodo = nombres[i];
            int energia = 5;
            int hambre = 5;
            int felicidad = 5;
            int dinero = 5;
            int comida = 0;
            System.out.println("\n🥚 Ha nacido " + apodo + " " + mascota + " ¡Cuídalo bien!\n");
            // Empezamos con el bucle de eleccion y mostrando el menu

            while (true){
                String menu = (mascota +  " " +apodo +"\n" +
                        "Energia: " + energia + " ⚡ | Hambre: " + hambre + " 🍕 | Felicidad: " + felicidad + " 😂 | Dinero: " + dinero + " 💰 \n" +
                        "---------------------------------------------------------- \n" +
                        "1. Dar de comer \n" +
                        "2. Jugar \n" +
                        "3. Dormir \n" +
                        "4. Tienda \n" +
                        "5. Ver estado \n" +
                        "6. Salir");
                System.out.println(menu);
                int opcion = sc.nextInt();
                if (opcion==1){ //Dar de comer al animal
                    if (comida==0){
                        System.out.println("No tienes comida suficiente ve a la tienda a comprar");
                        Thread.sleep(500);
                    }
                    else{
                        System.out.println("Cuanta comida quieres darle: Tienes:" + comida);
                        Thread.sleep(750);
                        int alimentar = sc.nextInt();
                        if (alimentar <= 0){
                            System.out.println("Cantidad no valida");
                        }
                        else if (alimentar>comida){
                            System.out.println("No tienes suficiente comida, compra mas en la tienda");
                        }
                        else {
                            System.out.println("mmmm Que ricooo, gracias");
                            Thread.sleep(500);
                            comida -= alimentar;
                            hambre += alimentar * 3;
                            energia -= alimentar;
                        }
                    }
                }
                else if (opcion == 2) { // Jugar con el animal
                    if (energia < 2) {
                        System.out.println(apodo + " " + mascota + " esta muy cansado, dejalo dormir 😴");
                    }
                    else {
                        System.out.println("Escoge a que quieres jugar con: " + apodo + " " + mascota + "\n 1. Piedra, papel y tijera \n 2. A los dados");
                        int opcionjuego = sc.nextInt();
                        if (opcionjuego==1){ //Piedra papel tijera
                            int numcpu = random.nextInt(3)+1;
                            System.out.println("Has escogido Piedra, Papel, Tijera, escoge una opcion:\n 1.Piedra \n 2. Papel \n 3. Tijera");
                            int numjug = sc.nextInt();
                            String[] jugadas = {"", "Piedra", "Papel", "Tijera"};
                            System.out.println("Yo he sacado: " + jugadas[numcpu]);
                            hambre -= 1; // Jugar da hambre
                            if (numjug==numcpu)
                                System.out.println("Empate");
                            else if (numjug == 1 && numcpu == 3) {
                                System.out.println("Ganaste");
                                felicidad += 2;
                                dinero += 3;
                                energia -= 2;
                            } else if (numjug == 2 && numcpu == 1) {
                                System.out.println("Ganaste");
                                felicidad += 2;
                                dinero += 3;
                                energia -= 2;
                            } else if (numjug == 3 && numcpu == 2) {
                                System.out.println("Ganaste");
                                felicidad += 2;
                                dinero += 3;
                                energia -= 2;
                            }else {
                                System.out.println("Perdiste");
                                felicidad -=1;
                            }
                        }
                        else if (opcionjuego == 2){
                            System.out.println("Has elegido los dados ganas si sacas un numero mayor:");
                            System.out.println("Tiro los dados y...");
                            Thread.sleep(500);
                            int dadocpu = random.nextInt(6)+1;
                            int dadojug = random.nextInt(6)+1;
                            System.out.println("He sacado: " + dadocpu + "\n y tu...");
                            Thread.sleep(600);
                            System.out.println(dadojug);
                            Thread.sleep(400);
                            hambre -= 1; // Jugar da hambre
                            if (dadocpu<dadojug){
                                System.out.println("Ganaste");
                                felicidad += 2;
                                dinero += 3;
                                energia -= 2;
                            } else if (dadocpu==dadojug) {
                                System.out.println("Empate");
                            }else {
                                System.out.println("Has perdido");
                                felicidad -=1;
                            }
                        }
                        else {
                            System.out.println("Opcion no valida");
                        }
                    }
                }
                else if (opcion ==3) { // Dormir al animal
                    System.out.println(apodo +"  " + mascota+ " esta durmiendo placidamente espera... ");
                    Thread.sleep(10000);
                    energia +=4;
                    felicidad -= 1;
                    hambre -= 2; // Se despierta con hambre
                }
                else if (opcion ==4) { // Ir a la tienda
                    System.out.println("Bienvenido a CROQUEJAS que cantidad deseas comprar\n el precio es de 2 monedas");
                    int cantidad = sc.nextInt();
                    if (cantidad <= 0){
                        System.out.println("Cantidad no valida");
                    }
                    else if (dinero<(cantidad*2)){
                        System.out.println("Dinero insuficiente");
                    } else {
                        comida += cantidad;
                        dinero -= cantidad*2;
                        System.out.println("Gracias por tu compra te quedan: " + dinero +" monedas y tienes: " + comida + " disponible");
                    }

                }
                else if (opcion ==5) { // Ver estado del animal
                    String estado = "Energia: " + energia + " ⚡ | Hambre: " + hambre + " 🍕 | Felicidad: " + felicidad + " 😂 | Dinero: " + dinero + " 💰 \n";
                    System.out.println(estado);
                    Thread.sleep(1000);
                }
                else if (opcion ==6) { // Salir del todo
                    seguirJugando = false;
                    break;
                }
                else { // Si se escoje mal
                    System.out.println("\nEscoge una opcion valida \n\n");
                }

                // Muerte: se comprueba despues de cada accion
                if (energia <= 0 || hambre <= 0 || felicidad <= 0) {
                    Thread.sleep(500);
                    System.out.println("\n💀 " + apodo + " " + mascota + " ha muerto...");
                    if (energia <= 0) System.out.println("Causa: agotamiento ⚡");
                    if (hambre <= 0) System.out.println("Causa: hambre 🍕");
                    if (felicidad <= 0) System.out.println("Causa: tristeza 😢");
                    Thread.sleep(1000);

                    System.out.println("\n¿Quieres crear una nueva mascota? (si/no)");
                    String respuesta = sc.next();
                    if (!respuesta.equals("si")) {
                        seguirJugando = false;
                    }
                    break; // Sale de esta partida (si seguirJugando es true, empieza otra)
                }
            }
        }
        System.out.println("¡Gracias por jugar! 👋");
    }
}