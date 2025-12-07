package edu.loyola.cs485.model.dao;

import edu.loyola.cs485.model.entity.User;

import java.sql.*;
import java.util.List;

public class UserDAO extends AbstractDAO<User> {

    @Override
    public void create(User entity) throws SQLException {

    }

    @Override
    public User read(int ID) throws SQLException {
        return null;
    }

    @Override
    public void update(User entity) throws SQLException {

    }

    @Override
    public void delete(int ID) throws SQLException {

    }

    @Override
    public List<User> list() throws SQLException {
        return List.of();
    }

    @Deprecated
    public User loginUnsecure(String Login, String Password) throws SQLException {
        String sql = "SELECT * FROM user WHERE login = '"
                +Login+"' AND password = '"+Password+"'";
        System.out.println(sql);
        Connection con = getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        User logged = null;
        if(rs.next()) {
            logged = new User();
            logged.setId(rs.getInt("id_user"));
            logged.setLogin(rs.getString("login"));
            logged.setPassword(rs.getString("password"));
            logged.setPermission(rs.getInt("permission"));
        }
        con.close();
        return logged;
    }

    public User loginSecure(String Login, String Password) throws SQLException {
        String sql = "SELECT * FROM user WHERE login = ? AND password = ? ";
        System.out.println(sql);
        Connection con = getConnection();
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, Login);
        pst.setString(2, Password);
        ResultSet rs = pst.executeQuery(sql);

        User logged = null;
        if(rs.next()) {
            logged = new User();
            logged.setId(rs.getInt("id_user"));
            logged.setLogin(rs.getString("login"));
            logged.setPassword(rs.getString("password"));
            logged.setPermission(rs.getInt("permission"));
        }
        con.close();
        return logged;
    }


}
