package school.sptech;

public class Piloto {

    private String nome;
    private int numeroCarro;
    private String nacionalidade;
    private Equipe equipe;
    private int pontosTemporada;

    public Piloto(String nome, int numeroCarro, String nacionalidade) {
        if (numeroCarro <= 0) {
            throw new IllegalArgumentException(
                    "O número do carro deve ser positivo."
            );
        }

        this.nome = nome;
        this.numeroCarro = numeroCarro;
        this.nacionalidade = nacionalidade;
        this.pontosTemporada = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getNumeroCarro() {
        return numeroCarro;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public int getPontosTemporada() {
        return pontosTemporada;
    }

    public void adicionarPontos(int pontos) {
        if (pontos < 0) {
            throw new IllegalArgumentException(
                    "Os pontos não podem ser negativos."
            );
        }

        pontosTemporada += pontos;
    }

    // Utilizado pela classe Equipe para manter o relacionamento.
    void definirEquipe(Equipe equipe) {
        this.equipe = equipe;
    }

    public void exibirFicha() {
        System.out.println("Nome: " + nome);
        System.out.println("Número: " + numeroCarro);
        System.out.println("Nacionalidade: " + nacionalidade);
        System.out.println(
                "Equipe: " + (equipe == null
                        ? "Sem equipe"
                        : equipe.getNome())
        );
        System.out.println("Pontos: " + pontosTemporada);
    }

    @Override
    public String toString() {
        return numeroCarro + " - " + nome
                + " (" + pontosTemporada + " pontos)";
    }
}
