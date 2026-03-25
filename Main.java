import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Random sorteio = new Random();

        // 1. Banco de dados de caracteres permitidos
        String maiusculas = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String minusculas = "abcdefghijklmnopqrstuvwxyz";
        String numeros = "0123456789";
        String simbolos = "!@#$%&*()_+-=[]{}";
        
        // Juntamos tudo em uma única "super string"
        String todosCaracteres = maiusculas + minusculas + numeros + simbolos;

        System.out.println("--- GERADOR DE SENHAS SEGURAS ---");
        System.out.print("Quantos caracteres você deseja na senha? (Recomendado: 12+): ");
        
        try {
            int tamanho = leitor.nextInt();

            if (tamanho < 4) {
                System.out.println(">>> Erro: Senha muito curta para ser segura!");
            } else {
                String senhaGerada = "";

                // 2. Loop para sortear cada caractere
                for (int i = 0; i < tamanho; i++) {
                    // Sorteia um número entre 0 e o tamanho total da nossa super string
                    int indiceSorteado = sorteio.nextInt(todosCaracteres.length());
                    
                    // Pega o caractere que está naquela posição e gruda na senha
                    senhaGerada += todosCaracteres.charAt(indiceSorteado);
                }

                // 3. Resultado final
                System.out.println("\n====================================");
                System.out.println("SUA NOVA SENHA: " + senhaGerada);
                System.out.println("====================================");
                System.out.println("Dica: Nunca anote senhas em papéis ou arquivos sem senha!");
            }

        } catch (Exception e) {
            System.out.println(">>> Erro: Por favor, digite um número inteiro para o tamanho.");
        }

        leitor.close();
    }
}