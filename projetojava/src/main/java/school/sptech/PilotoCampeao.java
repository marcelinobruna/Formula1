package school.sptech;
public class PilotoCampeao extends Piloto {

    private int titulosMundiais;
    private int anoPrimeiroTitulo;

    public PilotoCampeao(
            String nome,
            int numeroCarro,
            String nacionalidade,
            int titulosMundiais,
            int anoPrimeiroTitulo) {

        super(nome, numeroCarro, nacionalidade);

        if (titulosMundiais < 1 || anoPrimeiroTitulo <= 0) {
            throw new IllegalArgumentException(
                    "Os dados do título são inválidos."
            );
        }

        this.titulosMundiais = titulosMundiais;
        this.anoPrimeiroTitulo = anoPrimeiroTitulo;
    }

    public int getTitulosMundiais() {
        return titulosMundiais;
    }

    public int getAnoPrimeiroTitulo() {
        return anoPrimeiroTitulo;
    }

    public void comemorarComChampagne() {
        System.out.println(
                "Parabéns, " + getNome()
                        + "! Vamos comemorar o título!"
        );
    }

    public void exibirTitulo() {
        System.out.println("Campeão: " + getNome());
        System.out.println(
                "Títulos mundiais: " + titulosMundiais
        );
        System.out.println(
                "Ano do primeiro título: " + anoPrimeiroTitulo
        );
    }
}
