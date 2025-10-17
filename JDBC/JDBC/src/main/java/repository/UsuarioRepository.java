package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Usuario;

public class UsuarioRepository {
    public void insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios (NOMBRE, EDAD) VALUES (?, ?)";

        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, usuario.getNombre());
            preparedStatement.setLong(2, usuario.getEdad());

            preparedStatement.executeUpdate();

            System.out.println("Usuario insertado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Usuario> listaruUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection connection = Conexion.getConnection()) {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                usuarios.add(new Usuario(
                        resultSet.getLong("id"),
                        resultSet.getString("nombre"),
                        resultSet.getLong("edad")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return usuarios;
    }

    public Usuario buscarUsuarioPorId(Long id) {
        Usuario usuario = null;
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        try (Connection conexion = Conexion.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario(
                        rs.getLong("id"),
                        rs.getString("nombre"),
                        rs.getLong("edad")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return usuario;
    }

    public boolean actualizarUsuario(Long id, String nuevoNombre, Long nuevaEdad) {
        boolean actualizado = false;
        String sql = "UPDATE usuarios SET nombre = ?, edad = ? WHERE id = ?";
        try (Connection conexion = Conexion.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, nuevoNombre);
            ps.setLong(2, nuevaEdad);
            ps.setLong(3, id);
            actualizado = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return actualizado;
    }

    public boolean eliminarUsuario(Long id) {
        boolean eliminado = false;
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (Connection conexion = Conexion.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setLong(1, id);
            eliminado = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return eliminado;
    }
}
