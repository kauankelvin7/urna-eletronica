package urnaeletronica;

import java.util.ArrayList;
import java.util.List;

public class Urna {
    private List<Candidato> candidatos;

    public Urna() {
        candidatos = new ArrayList<>();
    }

    public void adicionarCandidato(Candidato c) {
        candidatos.add(c);
    }

    public Candidato buscarCandidato(int numero) {
        for (Candidato c : candidatos) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null; // voto nulo
    }

    public void exibirResultado() {
        System.out.println("\n===== RESULTADO FINAL =====");
        for (Candidato c : candidatos) {
            System.out.println(c);
        }
    }
}
