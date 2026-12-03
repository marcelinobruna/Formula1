package school.sptech.repository;

import school.sptech.Piloto;
import school.sptech.Equipe;
import school.sptech.database.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PilotoRepository {

    public void cadastrar(Piloto piloto, int equipeId) {

        String sql = """
            INSERT INTO piloto
            (nome, numero_carro, nacionalidade, equipe_id)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, piloto.getNome());
            comando.setInt(2, piloto.getNumeroCarro());
            comando.setString(3, piloto.getNacionalidade());
            comando.setInt(4, equipeId);

            comando.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Erro ao cadastrar piloto: " + e.getMessage()
            );
        }
    }

    public List<Piloto> listar() {

        List<Piloto> pilotos = new ArrayList<>();
        Map<Integer, Equipe> equipes = new HashMap<>();

        String sql = """
            SELECT
                p.nome,
                p.numero_carro,
                p.nacionalidade,
                p.pontos_temporada,
                e.id AS equipe_id,
                e.nome AS equipe_nome,
                e.pais_origem,
                e.chefe_equipe
            FROM piloto p
            INNER JOIN equipe e
                ON p.equipe_id = e.id
            ORDER BY p.nome
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                int equipeId = resultado.getInt("equipe_id");

                Equipe equipe = equipes.get(equipeId);

                if (equipe == null) {

                    equipe = new Equipe(
                            resultado.getString("equipe_nome"),
                            resultado.getString("pais_origem"),
                            resultado.getString("chefe_equipe")
                    );

                    equipes.put(equipeId, equipe);
                }

                Piloto piloto = new Piloto(
                        resultado.getString("nome"),
                        resultado.getInt("numero_carro"),
                        resultado.getString("nacionalidade")
                );

                piloto.adicionarPontos(
                        resultado.getInt("pontos_temporada")
                );

                equipe.carregarPiloto(piloto);

                pilotos.add(piloto);
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Erro ao listar pilotos: " + e.getMessage()
            );
        }

        return pilotos;
    }
}