package urnaeletronica;

public class Main {
    public static void main(String[] args) {
        Urna urna = new Urna();

        urna.adicionarCandidato(new Candidato(10, "Alice"));
        urna.adicionarCandidato(new Candidato(20, "Bruno"));
        urna.adicionarCandidato(new Candidato(30, "Carla"));

        Votacao votacao = new Votacao(urna);
        votacao.iniciar(5);

        urna.exibirResultado();
    }
}
