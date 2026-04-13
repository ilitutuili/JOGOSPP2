import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Map<String, TemaFactory> fabricas = new HashMap<>();

        fabricas.put("medieval", new MedievalFactory());
        fabricas.put("futurista", (TemaFactory) new FuturistaFactory());
        fabricas.put("fantasia", new FantasiaFactory());

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Escolha o tema: medieval | futurista | fantasia");
            String escolha = sc.nextLine().toLowerCase();

            TemaFactory factory = fabricas.get(escolha);

            if (factory == null) {
                System.out.println("Tema inválido!");
                return;
            }

            Personagem personagem = factory.criarPersonagem();
            Arma arma = factory.criarArma();
            Transporte transporte = factory.criarTransporte();

            System.out.println("\n=== Tema " + escolha.toUpperCase() + " ===");

            personagem.exibirInfo();
            arma.exibirInfo();
            transporte.exibirInfo();

            personagem.atacar();
            transporte.mover();
        }
    }
}