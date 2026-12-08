package gestiohotels_exerciciavaluable;

import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;
public class GestioReservesHotel {

    private static final int CAPACITAT_ESTANDARD = 30;
    private static final int CAPACITAT_SUITE = 20;
    private static final int CAPACITAT_DELUXE = 10;
    private static final double IVA = 0.21; 

    private static HashMap<String, Double> preusHabitacions = new HashMap<>();
    private static HashMap<String, Double> preusServeis = new HashMap<>();
    private static HashMap<String, Integer> disponibilitat = new HashMap<>();
    private static HashMap<Integer, String> reserves = new HashMap<>();
    private static HashMap<Integer, Double> preusReserves = new HashMap<>();
    private static HashMap<Integer, String> tipusReserves = new HashMap<>();

    public static void main(String[] args) {
        inicialitzarPreus();
        Scanner sc = new Scanner(System.in);
        int opcio =0;
        do { 
            mostrarMenu();
            opcio = sc.nextInt();
            switch (opcio) {
                case 1:
                    reservarHabitacio(sc);
                    break; 
                case 2:
                    alliberarHabitacio(sc);
                    break;
                case 3: 
                    consultarDisponibilitat();
                    break;
                case 4: 
                    consultarDadesReserva(sc);
                    break;
                case 5: 
                    consultarReservesPerTipus(sc);
                    break;
                case 6:
                    System.out.println("Sortint del sistema...");
                    break;
                default:    
                    System.out.println("Opció no vàlida.");
                    break;
            }
        } while (opcio != 6);
        sc.close();  
    }

    public static void mostrarMenu() {
        System.out.println("Benvingut al sistema de reserves d'hotel");
        System.out.println("1. Reservar una habitació");
        System.out.println("2. Alliberar una habitació");
        System.out.println("3. Consultar disponibilitat");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves per tipus");
        System.out.println("6. Sortir");
        System.out.print("Tria una opció: ");
    }

    public static void reservarHabitacio (Scanner sc) {
        System.out.println("Tipus disponibles: ");
        System.out.println("1.Estàndard-50 per nit");
        System.out.println("2.Suite-100 per nit");
        System.out.println("3.Deluxe-150 per nit");
        System.out.println("0.Sortir");
        System.out.print("Tria tipus: ");
        
        int opcioTipus = sc.nextInt();
        if (opcioTipus == 0) {
            return;
        }

        String tipus = "";
        if (opcioTipus == 1) {
            tipus = "Estandard";
        } else if (opcioTipus == 2) {
            tipus = "Suite";
        } else if (opcioTipus == 3) {
            tipus = "Deluxe";
        } else {
            System.out.println("Opció no vàlida.");
            return;
        }

        if (disponibilitat.get(tipus) <= 0) {
            System.out.println("No queden habitacions disponibles");
            return;
        }

        ArrayList<String> serveisDisponibles = new ArrayList<>();
        double preuServeis = 0;
        int opcioServei;
        do{
            System.out.println("Serveis disponibles: ");
            System.out.println("1.Esmorzar-10€");
            System.out.println("2.Gimnàs-15€");
            System.out.println("3.Spa-20€");
            System.out.println("4.Piscina-25€");
            System.out.println("0.Sortir");
            System.out.print("Tria serveis: ");
            opcioServei = sc.nextInt();
            
            if (opcioServei == 1) {
                serveisDisponibles.add("Esmorzar");
                preuServeis += preusServeis.get("Esmorzar");
            } else if (opcioServei == 2) {
                    serveisDisponibles.add("Gimnàs");
                    preuServeis += preusServeis.get("Gimnàs");
            } else if (opcioServei == 3) {
                serveisDisponibles.add("Spa");
                preuServeis += preusServeis.get("Spa");
            } else if (opcioServei == 4) {
                serveisDisponibles.add("Piscina");
                preuServeis += preusServeis.get("Piscina");
            } else if (opcioServei != 0) {
                System.out.println("Opció no vàlida.");
            }
        } while (opcioServei != 0);

        double preuHabitacio = preusHabitacions.get(tipus);
        double preuTotal = (preuHabitacio + preuServeis) * (1 + IVA);
        
        int codi;
        do {
            codi = 100 + (int)(Math.random() * 900);
        } while (reserves.containsKey(codi));
      
        String dades = "Tipus: " + tipus + " | Serveis: " + serveisDisponibles + " | Preu total: " + String.format("%.2f", preuTotal) + "€";
        reserves.put(codi, dades);
        preusReserves.put(codi, preuTotal);
        tipusReserves.put(codi, tipus);
        disponibilitat.put(tipus, disponibilitat.get(tipus) - 1);

        System.out.println("Reserva creada.");
        System.out.println("Codi de reserva: " + codi);
        System.out.println("Preu total: " + String.format("%.2f", preuTotal) + "€");
    }
    public static void alliberarHabitacio(Scanner sc) {
        System.out.print("Introdueix el codi de reserva (0 per a eixir): ");
        int codi = sc.nextInt();
        if (codi == 0) {
            System.out.println("Sortint...");
            return;
        }
        if (!reserves.containsKey(codi)) {
            System.out.println("Codi de reserva no trobat.");
            return;
        }
        String tipus = tipusReserves.get(codi);
        reserves.remove(codi);
        preusReserves.remove(codi);
        tipusReserves.remove(codi);
        disponibilitat.put(tipus, disponibilitat.get(tipus) + 1);
        System.out.println("Reserva amb codi " + codi + " alliberada correctament.");
    }
    public static void consultarDisponibilitat() {
     int lliuresEstandard = disponibilitat.get("Estandard");
    int ocupadesEstandard = CAPACITAT_ESTANDARD - lliuresEstandard;

    int lliuresSuite = disponibilitat.get("Suite");
    int ocupadesSuite = CAPACITAT_SUITE - lliuresSuite;

    int lliuresDeluxe = disponibilitat.get("Deluxe");
    int ocupadesDeluxe = CAPACITAT_DELUXE - lliuresDeluxe;

    System.out.println("Estandard: " + lliuresEstandard + " lliures, " + ocupadesEstandard + " ocupades");
    System.out.println("Suite: " + lliuresSuite + " lliures, " + ocupadesSuite + " ocupades");
    System.out.println("Deluxe: " + lliuresDeluxe + " lliures, " + ocupadesDeluxe + " ocupades");
    }
    public static void consultarDadesReserva(Scanner sc) {
        System.out.print("Introdueix el codi de reserva (0 per a eixir): ");
        int codi = sc.nextInt();
        if (codi == 0) {
            System.out.println("Sortint...");
            return;
        }
        if (!reserves.containsKey(codi)) {
            System.out.println("Codi de reserva no trobat.");
            return;
        }
       System.out.println("Codi de reserva: " + codi + " " + reserves.get(codi));
    }
    public static void consultarReservesPerTipus(Scanner sc) {
        System.out.println("Tipus disponibles: ");
        System.out.println("1.Estàndard");
        System.out.println("2.Suite");
        System.out.println("3.Deluxe");
        System.out.println("0.Sortir");
        System.out.print("Tria tipus: ");
        int opcioTipus = sc.nextInt();
        if (opcioTipus == 0) {
            return;
        }
        String tipus = "";
        if (opcioTipus == 1) {  
            tipus = "Estandard";
        } else if (opcioTipus == 2) {
            tipus = "Suite";
        } else if (opcioTipus == 3) {
            tipus = "Deluxe";
        } else {
            System.out.println("Opció no vàlida.");
            return;
        }
        boolean trobat = false;
        for (int codi : tipusReserves.keySet()) {
            if (tipusReserves.get(codi).equals(tipus)) {
                System.out.println("Codi de reserva: " + codi + " " + reserves.get(codi));
                trobat = true;  
            }
        }
        if (!trobat) {
            System.out.println("No hi ha reserves per aquest tipus.");
        }
    }
    public static void inicialitzarPreus() {
        preusHabitacions.put("Estandard", 50.0);
        preusHabitacions.put("Suite", 100.0);
        preusHabitacions.put("Deluxe", 150.0);

        preusServeis.put("Esmorzar", 10.0);
        preusServeis.put("Gimnàs", 15.0);
        preusServeis.put("Spa", 20.0);
        preusServeis.put("Piscina", 25.0);

        disponibilitat.put("Estandard", CAPACITAT_ESTANDARD);
        disponibilitat.put("Suite", CAPACITAT_SUITE);
        disponibilitat.put("Deluxe", CAPACITAT_DELUXE);
    }
}