import java.util.Scanner;

import Classe.Pilha;

public class VerificadorPalindromo {
    public static boolean verificadorPalindromo(String palavra){
        String palavraLimpa = limparString(palavra);

        Pilha pilha = new Pilha(palavraLimpa.length());
        for (int i = 0; i < palavraLimpa.length(); i++){
            pilha.empilhar(palavraLimpa.charAt(i));
        }
        StringBuilder palavraInvertida = new StringBuilder();
        while (!pilha.estaVazia()) {
            palavraInvertida.append(pilha.desempilhar());
        }
        return palavraLimpa.equals(palavraInvertida.toString());
    }

    public static boolean verificadorPalindromoOtimizado(String palavra){
        String palavraLimpa = limparString(palavra);
        int tamanho = palavraLimpa.length();
        Pilha pilha = new Pilha(tamanho);

        int meio = tamanho / 2;

        for(int i = 0; i < meio; i++){
            pilha.empilhar(palavraLimpa.charAt(i));
        }

        int inicioSegundaMetade = (tamanho % 2 != 0) ? meio + 1 : meio;

        for(int i = inicioSegundaMetade; i < tamanho; i++){
            if (pilha.desempilhar() != palavraLimpa.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    private static String limparString(String texto){
        return texto.replaceAll("[^a-zA-ZÀ-ÿ]", "").toLowerCase();
    }

    public static void testaPalindromo(){
        String[] palavraTeste = {
            "arara",
            "radar",
            "osso",
            "ovo",
            "python",
            "casa",
            "Ana",
            "Ame a ema",
            "A torre da derrota",
            "Socorram-me, subi no ônibus em Marrocos",
            "Anotaram a data da maratona"
        };

        System.out.println("=".repeat(60));
        System.out.println("VERIFICADOR DE PALINDROMOS");
        System.out.println("=".repeat(60));

        for(String palavra : palavraTeste){
            boolean resultado = verificadorPalindromo(palavra);
            String status = resultado ? "V PALINDROMO" : "X NÃO E PALINDROMO";
            System.out.printf("%-40s -> %s%n", "'" + palavra + "'", status);
        }

        System.out.println("=".repeat(60));
    }
    public static void modoInterativo(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n MODO INTERATIVO - VERIFICADOR PALINDROMO");
        System.out.println("Digite 'Sair' para encerrar o programa");
        System.out.println("-".repeat(60));

        while (true) {
            System.out.print("\nDigite uma palavra/frase: ");
            String entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("Sair")) {
                break;
            }

            boolean resultado = verificadorPalindromo(entrada);

            if (resultado) {
                System.out.println(entrada + "' É UM PALÍNDROMO!");
            } else{
                System.out.println(entrada + "' NÃO é um palíndromo");
            }

            boolean resultadoOtimizado = verificadorPalindromoOtimizado(entrada);
            System.out.println(" (Otimizado): " + resultadoOtimizado);
        }

        scanner.close();
        System.out.println("Programa encerrado!");
    }

    public static void main(String[] args) {
        testaPalindromo();

        modoInterativo();
    }
}
