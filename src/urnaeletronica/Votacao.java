package urnaeletronica;

import java.util.Scanner;

public class Votacao {
    private Urna urna;
    private Scanner sc;

    public Votacao(Urna urna) {
        this.urna = urna;
        sc = new Scanner(System.in);
    }

    public void iniciar(int qtdEleitores) {
        for (int i = 1; i <= qtdEleitores; i++) {
            System.out.println("\nEleitor " + i + ", digite o número do candidato:");
            int numero = sc.nextInt();
            Candidato candidato = urna.buscarCandidato(numero);

            if (candidato != null) {
                candidato.adicionarVoto();
                System.out.println("Voto confirmado para: " + candidato.getNome());
            } else {
                System.out.println("Voto nulo!");
            }
        }
    }
}
