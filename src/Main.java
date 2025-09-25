

public class Main {
    public static void main(String[] args) {
        String juego = "LoL";
        int kills = 30;
        int muertes = 0;
        int assist = 40;
        int tiempo = 70;
        int objetivos = 7;
        boolean desconexion = false;
        int daño_hecho= 19000;
        int daño_recibido = 0;
        int oro = 15000;
        double KDA= 0;
        int puntos = 0;

        if ((desconexion && tiempo < 5 )|| (muertes == 0 && kills ==0 && assist == 0 && tiempo<2) ) {
            if (desconexion == true && tiempo < 5){
                System.out.println("Logro desbloqueado: Rage quit");
        }
            System.out.println ("Partida inválida, no se mostrarán más logros ni estadísticas");
        }
        else if (desconexion) {
            System.out.println("Partida inválida, no se mostrarán más logros ni estadísticas");
        }
         if (!desconexion){
            System.out.println("Partida completada");



        if (muertes == 0)
            {
            KDA = kills + assist;
            System.out.println("El jugador tuvo un KDA de " + KDA);
            }
        else {
             KDA = (kills + assist) / muertes;
            System.out.println("El jugador tuvo un KDA de " + KDA);
        }

        if (KDA >= 5) {
            System.out.println("Tuviste un desempeño de un jugador pro");
        }
        if (3 <= KDA  && KDA < 5) {
            System.out.println("Tuviste un desempeño de un jugador bueno");
        }
        if (3> KDA && KDA >= 1){
            System.out.println ("Tuviste un desempeño de un jugador promedio");
        }
        if (KDA < 1) {
            System.out.println("Tuviste un jugador malo");
        }
        if (kills>=10) {
            System.out.println ("Logro desbloqueado: cazador experto");
        }
        if (muertes == 0 && kills >=5) {
            System.out.println("Logro desbloqueado: Intocable");
            puntos = puntos + 10;

        }
        if (daño_hecho > daño_recibido) {
            System.out.println("Logro desbloqueado: Dominio total");
            puntos = puntos + 10;
        }
        if (tiempo > 60){
            System.out.println("Logro desbloqueado: Toca césped");
            puntos = puntos + 10;
        }
        if (objetivos >=3) {
            System.out.println ("Logro desbloqueado: Atento al mapa");
            puntos = puntos + 10;
        }
        if (juego == "Fortnite") {
            if (kills >= 15 && muertes <=2) {
                System.out.println("Logro desbloqueado: Victoria agresiva");
                puntos = puntos + 10;
            }
            if (oro >= 2000){
                System.out.println("Logro desbloqueado: Logro desbloqueado: Tacaño");
                puntos = puntos + 10;
            }
        }
        if (juego == "LoL"){
            if (objetivos >= 2 && assist >= 10) {
                System.out.println("Logro desbloqueado: El mejor soporte");
                puntos = puntos + 10;
            }
            if (daño_hecho >= 3000 && muertes <=3) {
                System.out.println ("Logro desbloqueado: Equipo a la espalda");
                puntos = puntos + 10;
            }
        }
        if (juego == "Minecraft"){
            if (tiempo >= 45 && daño_recibido >= 0) {
                System.out.println ("Logro desbloqueado: Mundo pacífico");
                puntos = puntos + 20;
            }
            if (objetivos >= 5){
                System.out.println ("Logro desbloqueado: Constructor incansable");
                puntos = puntos + 20;
            }
        }
        if (juego =="Pokemon"){
            if (kills >= 6 && daño_recibido <= 1000) {
                System.out.println("Logro desbloqueado: Maestro Pokémon");
                puntos = puntos + 20;
            }
            if (assist >= 3) {
                System.out.println("Logro desbloqueado: Apoyo de equipo Pokémon");
                puntos = puntos + 20;
            }
            }
        if ((juego =="LoL" || juego== "Fortnite")&& (kills + assist)>=25){
            System.out.println ("Ofensiva Absoluta");
        }
        if (daño_recibido >= 0 && tiempo >= 30){
            System.out.println("Defensa perfecta");
        }

        System.out.println ("Tuviste una puntuación de "+ puntos);
        if (puntos >=60){
            System.out.println("Fuiste el MVP");
        }
         }
        }





        }


