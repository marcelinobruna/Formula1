
package school.sptech.repository;

import school.sptech.Equipe;
import school.sptech.database.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

    public class EquipeRepository {

        public void cadastrar(Equipe equipe) {

            String sql = """
           INSERT INTO equipe
            (nome, pais_origem, chefe_equipe)
            VALUES (?, ?, ?)
            """;

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement comando =
                         conexao.prepareStatement(sql)) {

                comando.setString(1, equipe.getNome());
                comando.setString(2, equipe.getPaisOrigem());
                comando.setString(3, equipe.getChefeEquipe());

                comando.executeUpdate();

            } catch (SQLException e) {
                throw new RuntimeException("Erro ao cadastrar equipe: " + e.getMessage());}
        }

        public List<Equipe> listar() {

            List<Equipe> equipes = new ArrayList<>();

            String sql = "SELECT * FROM equipe";

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement comando = conexao.prepareStatement(sql);
                 ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {

                    Equipe equipe = new Equipe(
                            resultado.getString("nome"),
                            resultado.getString("pais_origem"),
                            resultado.getString("chefe_equipe")
                    );

                    equipes.add(equipe);
                }

            } catch (SQLException e) {
                throw new RuntimeException("Erro ao listar equipes: " + e.getMessage());
            }

            return equipes;
        }




        public int buscarIdPorNome(String nome) {

            String sql = """
        SELECT id FROM equipe
        WHERE nome = ?
        """;

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement comando = conexao.prepareStatement(sql)) {

                comando.setString(1, nome);

                try (ResultSet resultado = comando.executeQuery()) {

                    if (resultado.next()) {
                        return resultado.getInt("id");
                    }
                }

                throw new RuntimeException("Equipe não encontrada.");

            } catch (SQLException e) {
                throw new RuntimeException(
                        "Erro ao buscar equipe: " + e.getMessage()
                );
            }
        }



    }


