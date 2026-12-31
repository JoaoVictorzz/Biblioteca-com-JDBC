package repository;

import connection.ConnectionFactory;
import dominio.Livro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LivroRepository {
    public static void save(Livro livro) {
        String sql =
                "INSERT INTO biblioteca.livro (id, autor, titulo, ano_publicacao, ISBN ) VALUES (DEFAULT, ?, ?, ?, ?);";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = criarPreparedStatementSave(conn, sql, livro)) {
            ps.execute();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static PreparedStatement criarPreparedStatementSave(Connection c, String sql, Livro livro) throws SQLException {
        PreparedStatement ps = c.prepareStatement(sql);
        ps.setString(1, livro.getAutor());
        ps.setString(2, livro.getTitulo());
        ps.setObject(3, livro.getAno_publicacao());
        ps.setString(4, livro.getIsbn());
        return ps;
    }

    public static List<Livro> findAll() {
        List<Livro> livros = new ArrayList<>();
        String sql = "SELECT id, autor, titulo, ano_publicacao, ISBN FROM biblioteca.livro;";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                Livro livro = Livro.builder().
                        id(rs.getInt("id")).
                        autor(rs.getString("autor")).
                        titulo(rs.getString("titulo")).
                        ano_publicacao(rs.getInt("ano_publicacao")).
                        isbn(rs.getString("ISBN")).build();
                livros.add(livro);
            }

        }
        catch(SQLException e) {
            e.printStackTrace();
        }
        return livros;
    }
}
