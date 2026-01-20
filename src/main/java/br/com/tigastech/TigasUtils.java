package br.com.tigastech;

import java.awt.Toolkit;

public class TigasUtils {

    // 1. Uma constante para a cor 
    public static final String VERDE_RETRO = "\u001B[32m";
    public static final String RESET = "\u001B[0m";

    // 2. O seu método de "Assinatura"
    public static void imprimirLento(String texto, int velocidade) {
        System.out.print(VERDE_RETRO);
        
        for (int i = 0; i < texto.length(); i++) {
            System.out.print(texto.charAt(i));
            
            // Isso Faz um Bipe ( ou deveria fazer)
            Toolkit.getDefaultToolkit().beep(); 

            try {
                Thread.sleep(velocidade);
            } catch (InterruptedException e) {
                System.out.println("Erro na pausa.");
            }
        }
        
        System.out.print(RESET);
        System.out.println(); // Pula linha no fim
    }

    public static void imprimirBannerAnimado(int delayPorLinha) {
        String banner = 
            "  _______ _                 _______      \n" +
            " |__   __(_)               |__   __|     \n" +
            "    | |   _  __ _  __ _ ___   | | ___  ___| |__  \n" +
            "    | |  | |/ _` |/ _` / __|  | |/ _ \\/ __| '_ \\ \n" +
            "    | |  | | (_| | (_| \\__ \\  | |  __/ (__| | | |\n" +
            "    |_|  |_|\\__, |\\__,_|___/  |_|\\___|\\___|_| |_|\n" +
            "             __/ |                               \n" +
            "            |___/                                ";

        String[] linhas = banner.split("\n");
        
        for (String linha : linhas) {
            System.out.println(VERDE_RETRO + linha + RESET);
            try {
                // Pequena pausa entre cada linha para dar a sensacao de "loading"
                Thread.sleep(delayPorLinha);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        System.out.println(VERDE_RETRO + " > Bem-vindo ao sistema TigasTech OS v1.0 <" + RESET);
        // Pequena pausa final antes de continuar para a proxima linha principal do main
        try {
           Thread.sleep(500); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }


}
