
package school.sptech.repository;

import school.sptech.Campeonato;
import school.sptech.database.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CampeonatoRepository {

    public void cadastrar(Campeonato campeonato) {

        String sql = """
            INSERT INTO campeonato (nome, ano)
            VALUES (?, ?)
            """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, campeonato.getNome());comando.setInt(2, campeonato.getAno());
            comando.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar campeonato: " + e.getMessage());}
    }

    public List<Campeonato> listar() {

        List<Campeonato> campeonatos = new ArrayList<>();

        String sql = """
            SELECT * FROM campeonato
            ORDER BY ano
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql); ResultSet resultado = comando.executeQuery()) {
            while (resultado.next()) {

                Campeonato campeonato = new Campeonato(resultado.getString("nome"), resultado.getInt("ano")
                );campeonatos.add(campeonato);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar campeonatos: " + e.getMessage());}

        return campeonatos;
    }

    public int buscarId(String nome, int ano) {

        String sql = """
        SELECT id FROM campeonato
        WHERE nome = ? AND ano = ?
        """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando =
                     conexao.prepareStatement(sql)) {

            comando.setString(1, nome);
            comando.setInt(2, ano);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getInt("id");
                }
            }

            throw new RuntimeException("Campeonato não encontrado.");

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Erro ao buscar campeonato: " + e.getMessage()
            );
        }
    }

}
