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

    public static Livro findById(int id) {
        String sql = "SELECT * FROM biblioteca.livro where id = ?;";
        try(Connection c = ConnectionFactory.getConnection();
            PreparedStatement ps = criarPreparedStatementFindById(c, sql, id);
            ResultSet rs = ps.executeQuery()) {

            if(!rs.next()) {
                throw new IllegalArgumentException("ID INVÁLIDO");
            }

            int idd = rs.getInt("id");
            String autor = rs.getString("autor");
            String titulo = rs.getString("titulo");
            Integer ano = rs.getInt("ano_publicacao");
            String isbn = rs.getString("ISBN");

            return Livro.builder().
                    id(idd).
                    autor(autor).
                    titulo(titulo).
                    ano_publicacao(ano).
                    isbn(isbn).
                    build();
        }
        catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static PreparedStatement criarPreparedStatementFindById(Connection c, String sql, int id) throws SQLException {
        PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, id);
        return ps;
    }
}
