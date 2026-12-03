package school.sptech;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import school.sptech.exceptions.EquipeCheiaException;
import school.sptech.exceptions.PilotoJaVinculadoException;

    public class Equipe {

        private String nome;
        private String paisOrigem;
        private String chefeEquipe;
        private final List<Piloto> pilotos;

        public Equipe(String nome, String paisOrigem, String chefeEquipe) {
            this.nome = nome;
            this.paisOrigem = paisOrigem;
            this.chefeEquipe = chefeEquipe;
            this.pilotos = new ArrayList<>();
        }

        public String getNome() {
            return nome;
        }

        public String getPaisOrigem() {
            return paisOrigem;
        }

        public String getChefeEquipe() {
            return chefeEquipe;
        }

        public List<Piloto> getPilotos() {
            return Collections.unmodifiableList(pilotos);
        }


        public void adicionarPiloto(Piloto piloto) {

            if (piloto == null) {
                throw new IllegalArgumentException(
                        "O piloto não pode ser nulo.");}
            if (pilotos.contains(piloto)) {
                return;}

            if (pilotos.size() >= 2) {
               throw new EquipeCheiaException();}
            if (piloto.getEquipe() != null
                    && piloto.getEquipe() != this) {throw new PilotoJaVinculadoException();}
            pilotos.add(piloto);
            piloto.definirEquipe(this);}

        // Utilizado para reconstruir os relacionamentos vindos do banco
        public void carregarPiloto(Piloto piloto) {

            if (piloto == null) {
                throw new IllegalArgumentException(
                        "O piloto não pode ser nulo."
                );
            }

            if (pilotos.contains(piloto)) {
                return;
            }

            pilotos.add(piloto);
            piloto.definirEquipe(this);
        }

        public int calcularPontosEquipe() {
            int total = 0;
            for (Piloto piloto : pilotos) {
                total += piloto.getPontosTemporada();}
            return total;}

        @Override
        public String toString() {
            return nome + " - " + calcularPontosEquipe() + " pontos";
        }
    }

