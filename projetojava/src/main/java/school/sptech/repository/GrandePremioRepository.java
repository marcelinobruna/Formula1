
package school.sptech.repository;

import school.sptech.GrandePremio;
import school.sptech.database.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class GrandePremioRepository {

    public void cadastrar(
            GrandePremio premio, int campeonatoId) {

        String sql = """
            INSERT INTO grande_premio
            (nome, circuito, data, campeonato_id)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, premio.getNome());
            comando.setString(2, premio.getCircuito());
            comando.setDate(
                    3,
                    Date.valueOf(premio.getData().substring(6, 10) + "-"
                                    + premio.getData().substring(3, 5) + "-" + premio.getData().substring(0, 2)));

            comando.setInt(4, campeonatoId);
            comando.executeUpdate();

        } catch (SQLException e) {throw new RuntimeException("Erro ao cadastrar Grande Prêmio: " + e.getMessage());}
    }

    public List<GrandePremio> listar() {

        List<GrandePremio> premios = new ArrayList<>();

        String sql = """
            SELECT * FROM grande_premio
            ORDER BY data
            """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement comando = conexao.prepareStatement(sql); ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                GrandePremio premio = new GrandePremio(
                        resultado.getString("nome"),
                        resultado.getString("circuito"),
                        resultado.getDate("data").toLocalDate().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                premios.add(premio);}

        } catch (SQLException e) {throw new RuntimeException("Erro ao listar Grandes Prêmios: " + e.getMessage());}
        return premios;
    }
}
