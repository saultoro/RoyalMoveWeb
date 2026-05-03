package dao;

import com.royalmove.ConexionBD;
import modelo.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    ConexionBD conexion = new ConexionBD();

    // INSERTAR USUARIO
    public void insertar(Usuario usuario) {

        Connection con = conexion.conectar();

        try {
            if (con == null) {
                System.out.println("Sin conexión a BD");
                return;
            }

            String sql = "INSERT INTO usuarios(nombre, correo, password) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getPassword());

            ps.executeUpdate();

            System.out.println("Usuario registrado correctamente");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // LISTAR USUARIOS
    public List<Usuario> listar() {

        List<Usuario> lista = new ArrayList<>();

        Connection con = conexion.conectar();

        try {
            String sql = "SELECT * FROM usuarios";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Usuario u = new Usuario();

                u.setNombre(rs.getString("nombre"));
                u.setCorreo(rs.getString("correo"));
                u.setPassword(rs.getString("password"));

                lista.add(u);
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR
    public void actualizar(int id, String nombre) {

        Connection con = conexion.conectar();

        try {
            String sql = "UPDATE usuarios SET nombre=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Usuario actualizado");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ELIMINAR
    public void eliminar(int id) {

        Connection con = conexion.conectar();

        try {
            String sql = "DELETE FROM usuarios WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Usuario eliminado");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}