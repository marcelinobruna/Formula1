package school.sptech;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

    public class GrandePremio {

        private String nome;
        private String circuito;
        private String data;
        private List<Piloto> gridLargada;
        private List<Piloto> resultadoCorrida;
        private boolean pontosDistribuidos;

        private static final int[] PONTUACAO = {
                25, 18, 15, 12, 10, 8, 6, 4, 2, 1
        };

        public GrandePremio(String nome, String circuito, String data) {
            this.nome = nome;
            this.circuito = circuito;
            this.data = data;
            this.gridLargada = new ArrayList<>();
            this.resultadoCorrida = new ArrayList<>();
            this.pontosDistribuidos = false;
        }

        public String getNome() {
            return nome;
        }

        public String getCircuito() {
            return circuito;
        }

        public String getData() {
            return data;
        }

        public List<Piloto> getGridLargada() {
            return Collections.unmodifiableList(gridLargada);
        }

        public List<Piloto> getResultadoCorrida() {
            return Collections.unmodifiableList(resultadoCorrida);
        }


        public void definirGrid(List<Piloto> grid) {

            if (grid == null || grid.isEmpty()) {
                throw new IllegalArgumentException(
                        "O grid de largada não pode estar vazio."
                );
            }

            if (pontosDistribuidos) {
                throw new IllegalStateException(
                        "A corrida já teve seus pontos distribuídos."
                );
            }

            // Verifica se existe algum piloto nulo
            for (Piloto piloto : grid) {
                if (piloto == null) {
                    throw new IllegalArgumentException(
                            "O grid não pode conter pilotos nulos."
                    );
                }
            }

            // Verifica pilotos repetidos
            if (grid.size() != new java.util.HashSet<>(grid).size()) {
                throw new IllegalArgumentException(
                        "O grid não pode conter pilotos repetidos."
                );
            }

            gridLargada = new ArrayList<>(grid);
            resultadoCorrida.clear();
        }



        public void registrarResultado(List<Piloto> resultado) {

            if (resultado == null || resultado.isEmpty()) {
                throw new IllegalArgumentException(
                        "O resultado não pode estar vazio."
                );
            }

            if (gridLargada.isEmpty()) {
                throw new IllegalStateException(
                        "Defina o grid de largada antes de registrar o resultado."
                );
            }

            if (pontosDistribuidos) {
                throw new IllegalStateException(
                        "Os pontos desta corrida já foram distribuídos."
                );
            }

            // Verifica pilotos nulos
            for (Piloto piloto : resultado) {
                if (piloto == null) {
                    throw new IllegalArgumentException(
                            "O resultado não pode conter pilotos nulos."
                    );
                }
            }

            // Verifica pilotos repetidos
            if (resultado.size() !=
                    new java.util.HashSet<>(resultado).size()) {

                throw new IllegalArgumentException(
                        "O resultado não pode conter pilotos repetidos."
                );
            }

            // Verifica se todos os pilotos estavam no grid
            if (!gridLargada.containsAll(resultado)) {
                throw new IllegalArgumentException(
                        "O resultado contém pilotos que não estavam no grid."
                );
            }

            resultadoCorrida = new ArrayList<>(resultado);
        }


        public void distribuirPontos() {
            if (pontosDistribuidos) {
                throw new IllegalStateException(
                        "Os pontos desta corrida já foram distribuídos."
                );
            }

            if (resultadoCorrida.isEmpty()) {
                throw new IllegalStateException(
                        "Registre o resultado antes de distribuir os pontos."
                );
            }

            for (int i = 0; i < resultadoCorrida.size(); i++) {
                if (i < PONTUACAO.length) {
                    resultadoCorrida.get(i).adicionarPontos(
                            PONTUACAO[i]
                    );
                }
            }

            pontosDistribuidos = true;
        }

        public void exibirResultado() {
            System.out.println("\nGrande Prêmio: " + nome);
            System.out.println("Circuito: " + circuito);
            System.out.println("Data: " + data);
            System.out.println("\nClassificação final:");

            for (int i = 0; i < resultadoCorrida.size(); i++) {
                Piloto piloto = resultadoCorrida.get(i);

                int pontos = i < PONTUACAO.length
                        ? PONTUACAO[i] : 0;

                System.out.println(
                        (i + 1) + "º - " + piloto.getNome()
                                + " | " + pontos + " pontos na corrida"
                );
            }
        }
    }