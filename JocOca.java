import java.util.Scanner;

public class JocOca {

    // --- VARIABLES GLOBALS ---
    static int[] tipusCasella = new int[64]; 
    static int[] destiCasella = new int[64];
    static String[] missatgeCasella = new String[64];

    static String[] nomsJugadors;
    static int[] posicionsJugadors;
    static int[] tornsEsperaJugadors;
    
    static int numJugadors;
    static boolean hiHaGuanyador = false;
    static Scanner teclat = new Scanner(System.in);

    // --- MAIN ---
    public static void main(String[] args) {
        inicialitzarTauler();
        configurarJugadors();
        jugarPartida();
    }

    // --- CONFIGURACIO DEL JOC ---
    public static void inicialitzarTauler() {
        int i;
        for (i = 0; i < 64; i++) {
            tipusCasella[i] = 0;
            destiCasella[i] = 0;
            missatgeCasella[i] = "";
        }

        configurarCasella(5, 1, 9, "De oca en oca i tiro perque em toca.");
        configurarCasella(9, 1, 14, "De oca en oca i tiro perque em toca.");
        configurarCasella(14, 1, 18, "De oca en oca i tiro perque em toca.");
        configurarCasella(18, 1, 23, "De oca en oca i tiro perque em toca.");
        configurarCasella(23, 1, 27, "De oca en oca i tiro perque em toca.");
        configurarCasella(27, 1, 32, "De oca en oca i tiro perque em toca.");
        configurarCasella(32, 1, 36, "De oca en oca i tiro perque em toca.");
        configurarCasella(36, 1, 41, "De oca en oca i tiro perque em toca.");
        configurarCasella(41, 1, 45, "De oca en oca i tiro perque em toca.");
        configurarCasella(45, 1, 50, "De oca en oca i tiro perque em toca.");
        configurarCasella(50, 1, 54, "De oca en oca i tiro perque em toca.");
        configurarCasella(54, 1, 59, "De oca en oca i tiro perque em toca.");
        configurarCasella(59, 1, 63, "De oca en oca i tiro perque em toca.");

        configurarCasella(6, 2, 12, "De pont a pont i tiro perque em porta el corrent.");
        configurarCasella(12, 2, 6, "De pont a pont i tiro perque em porta el corrent.");

        configurarCasella(19, 3, 0, "Has caigut a la Fonda. Un torn sense jugar."); 
        configurarCasella(26, 0, 0, "De dau a dau i tiro perque m'ha tocat."); 
        configurarCasella(31, 4, 0, "Has caigut al Pou. 2 torns sense moure o fins que vingui algu."); 
        configurarCasella(42, 5, 39, "Laberint! Torns a la 39."); 
        configurarCasella(52, 6, 0, "A la preso! 3 torns sense jugar."); 
        configurarCasella(53, 0, 0, "De dau a dau i tiro perque m'ha tocat."); 
        configurarCasella(58, 5, 0, "La Mort. Torns a comensar."); 
        configurarCasella(63, 7, 0, "Jardi de l'Oca. Has guanyat!"); 
    }

    public static void configurarCasella(int pos, int tipus, int desti, String mis) {
        tipusCasella[pos] = tipus;
        destiCasella[pos] = desti;
        missatgeCasella[pos] = mis;
    }

    public static void configurarJugadors() {
        int i;
        System.out.println("BENVINGUT AL JOC DE L'OCA");
        System.out.println("Quans jugadors sereu? (2-4)");
        numJugadors = teclat.nextInt();
        
        while (numJugadors < 2 || numJugadors > 4) {
            System.out.println("Error. Han de ser entre 2 i 4.");
            numJugadors = teclat.nextInt();
        }
        
        nomsJugadors = new String[numJugadors];
        posicionsJugadors = new int[numJugadors];
        tornsEsperaJugadors = new int[numJugadors];
        
        for (i = 0; i < numJugadors; i++) {
            System.out.println("Nom del jugador " + (i + 1) + ":");
            nomsJugadors[i] = teclat.next();
            posicionsJugadors[i] = 0;
            tornsEsperaJugadors[i] = 0;
        }
    }

    // --- FUNCIONS DEL JOC ---
    public static void jugarPartida() {
        int i;
        while (!hiHaGuanyador) {
            for (i = 0; i < numJugadors; i++) {
                if (hiHaGuanyador) break;
                gestionarTorn(i);
            }
        }
    }

    public static void gestionarTorn(int indexJugador) {
        String entrada;
        boolean repetir;
        
        System.out.println("__________________________________________");
        System.out.println("Es el torn del jugador " + (indexJugador + 1) + ", " + nomsJugadors[indexJugador] + ".");

        if (tornsEsperaJugadors[indexJugador] > 0) {
            System.out.println("Estas castigat. Et queden " + tornsEsperaJugadors[indexJugador] + " torns.");
            tornsEsperaJugadors[indexJugador] = tornsEsperaJugadors[indexJugador] - 1;
            return;
        }

        do {
            repetir = false;
            System.out.print(">> escriu 'tiro' per llansar: ");
            entrada = teclat.next();
            
            repetir = moureFitxa(indexJugador);

            if (posicionsJugadors[indexJugador] == 63) {
                System.out.println(missatgeCasella[63]);
                System.out.println("ENHORABONA " + nomsJugadors[indexJugador] + " HAS GUANYAT!");
                hiHaGuanyador = true;
                repetir = false;
            }

        } while (repetir && !hiHaGuanyador);
    }

    public static boolean moureFitxa(int index) {
        int dau1, dau2, total;
        boolean tornaATirar = false;
        int posActual = posicionsJugadors[index];

        if (posActual >= 60) {
            dau1 = (int)(Math.random() * 6) + 1;
            dau2 = 0;
            total = dau1;
            System.out.println("Has obtingut un " + dau1 + " (Nomes un dau).");
        } else {
            dau1 = (int)(Math.random() * 6) + 1;
            dau2 = (int)(Math.random() * 6) + 1;
            total = dau1 + dau2;
            System.out.println("Has obtingut un " + dau1 + " i " + dau2 + " = " + total + ".");
        }

        if (posActual == 0) {
            if ((dau1 == 3 && dau2 == 6) || (dau1 == 6 && dau2 == 3)) {
                System.out.println("Has tret 9 a la sortida (3 i 6). Vas a la 26.");
                posicionsJugadors[index] = 26;
                System.out.println(missatgeCasella[26]);
                return true; 
            }
            if ((dau1 == 4 && dau2 == 5) || (dau1 == 5 && dau2 == 4)) {
                System.out.println("Has tret 9 a la sortida (4 i 5). Vas a la 53.");
                posicionsJugadors[index] = 53;
                System.out.println(missatgeCasella[53]);
                return true;
            }
        }

        posicionsJugadors[index] = posicionsJugadors[index] + total;

        if (posicionsJugadors[index] > 63) {
            int sobrante = posicionsJugadors[index] - 63;
            posicionsJugadors[index] = 63 - sobrante;
            System.out.println("T'has pasat! Rebotes fins la casella " + posicionsJugadors[index]);
        } else {
            System.out.println("Avanses fins la casella " + posicionsJugadors[index] + ".");
        }

        tornaATirar = aplicarReglesCasella(index);
        
        return tornaATirar;
    }

    public static boolean aplicarReglesCasella(int index) {
        int pos = posicionsJugadors[index];
        int tipus = tipusCasella[pos];
        int k;
        boolean repetir = false;

        if (tipus != 0) {
            System.out.println("Casella n " + pos + ": " + missatgeCasella[pos]);
        }

        switch (tipus) {
            case 1: 
                posicionsJugadors[index] = destiCasella[pos];
                System.out.println("Saltes a la casella " + posicionsJugadors[index]);
                repetir = true;
                break;
                
            case 2: 
                posicionsJugadors[index] = destiCasella[pos];
                System.out.println("Saltes a la casella " + posicionsJugadors[index]);
                repetir = true;
                break;
                
            case 3: 
                tornsEsperaJugadors[index] = 1;
                break;
                
            case 4: 
                tornsEsperaJugadors[index] = 2;
                for (k = 0; k < numJugadors; k++) {
                    if (index != k && posicionsJugadors[k] == 31 && tornsEsperaJugadors[k] > 0) {
                        System.out.println("Has rescatat al jugador " + nomsJugadors[k] + " del pou!");
                        tornsEsperaJugadors[k] = 0;
                    }
                }
                break;
                
            case 5: 
                posicionsJugadors[index] = destiCasella[pos];
                System.out.println("Tornes a la casella " + posicionsJugadors[index]);
                break;
                
            case 6: 
                tornsEsperaJugadors[index] = 3;
                break;
        }
        return repetir;
    }
}