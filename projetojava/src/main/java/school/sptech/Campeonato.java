
package school.sptech;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import school.sptech.exceptions.CadastroDuplicadoException;

    public class Campeonato {

        private String nome;
        private int ano;

        private final List<Piloto> listaPilotos;
        private final List<Equipe> listaEquipes;
        private final List<GrandePremio> listaPremios;

        public Campeonato(String nome, int ano) {
            this.nome = nome;
            this.ano = ano;
            this.listaPilotos = new ArrayList<>();
            this.listaEquipes = new ArrayList<>();
            this.listaPremios = new ArrayList<>();
        }

        public String getNome() {
            return nome;}

        public int getAno() {
            return ano;
        }
        public List<Piloto> getListaPilotos() {
            return Collections.unmodifiableList(listaPilotos);
        }
        public List<Equipe> getListaEquipes() {
            return Collections.unmodifiableList(listaEquipes);
        }
        public List<GrandePremio> getListaPremios() {
            return Collections.unmodifiableList(listaPremios);
        }
        public void cadastrarPiloto(Piloto piloto) {
            if (piloto == null) {
                throw new IllegalArgumentException(
                        "O piloto já está cadastrado.");
            }

            if (listaPilotos.contains(piloto)) {
                throw new CadastroDuplicadoException(
                        "O piloto já está cadastrado.");
            }

            for (Piloto cadastrado : listaPilotos) {
                if (cadastrado.getNumeroCarro() == piloto.getNumeroCarro()) {
                    throw new IllegalArgumentException("Já existe um piloto com esse número.");}}
            listaPilotos.add(piloto);
        }

        public void cadastrarEquipe(Equipe equipe) {
            if (equipe == null) {
                throw new IllegalArgumentException("A equipe não pode ser nula.");
            }

            if (listaEquipes.contains(equipe)) {
                throw new IllegalArgumentException("A equipe já está cadastrada.");
            }

            listaEquipes.add(equipe);}

        public void adicionarPremio(GrandePremio premio) {
            if (premio == null) {
                throw new IllegalArgumentException("O Grande Prêmio não pode ser nulo.");
            }

            if (listaPremios.contains(premio)) {
                throw new IllegalArgumentException("O Grande Prêmio já está cadastrado.");
            }

            listaPremios.add(premio);
        }

        public Piloto buscarPilotoPorNumero(int numero) {
            for (Piloto piloto : listaPilotos) {
                if (piloto.getNumeroCarro() == numero) {
                    return piloto;}}
            return null;
        }

        public List<Piloto> calcularClassificacaoPilotos() {
            List<Piloto> classificacao =
                    new ArrayList<>(listaPilotos);

            classificacao.sort(Comparator.comparingInt(
                    Piloto::getPontosTemporada).reversed());
            return classificacao;
        }

        public List<Equipe> calcularClassificacaoEquipes() {
            List<Equipe> classificacao = new ArrayList<>(listaEquipes);

            classificacao.sort(Comparator.comparingInt(
                            Equipe::calcularPontosEquipe
                    ).reversed()
            );

            return classificacao;
        }

        public Piloto determinarCampeao() {
            List<Piloto> classificacao =
                    calcularClassificacaoPilotos();

            if (classificacao.isEmpty()) {
                return null;
            }

            return classificacao.get(0);
        }

        public Equipe determinarEquipeCampea() {
            List<Equipe> classificacao =
                    calcularClassificacaoEquipes();

            if (classificacao.isEmpty()) {
                return null;
            }

            return classificacao.get(0);
        }

        public void exibirClassificacaoPilotos() {
            System.out.println(
                    "\n=== Classificação de Pilotos - "
                            + nome + " " + ano + " ==="
            );

            List<Piloto> classificacao =
                    calcularClassificacaoPilotos();

            for (int i = 0; i < classificacao.size(); i++) {
                Piloto piloto = classificacao.get(i);

                System.out.println(
                        (i + 1) + "º - " + piloto.getNome()
                                + " | " + piloto.getPontosTemporada()
                                + " pontos"
                );
            }
        }

        public void exibirClassificacaoEquipes() {
            System.out.println(
                    "\n=== Classificação de Equipes - "
                            + nome + " " + ano + " ==="
            );

            List<Equipe> classificacao =
                    calcularClassificacaoEquipes();

            for (int i = 0; i < classificacao.size(); i++) {
                Equipe equipe = classificacao.get(i);

                System.out.println(
                        (i + 1) + "º - " + equipe.getNome()
                                + " | " + equipe.calcularPontosEquipe()
                                + " pontos"
                );
            }
        }
    }


