package org.example.dao;

import org.example.mapper.UserRowMapper;
import org.example.mapper.UsersResultSetExtractor;
import org.example.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UserDaoImpl implements UserDao {

    @Autowired
    private UserRowMapper userRowMapper;

    @Autowired
    private UsersResultSetExtractor usersResultSetExtractor;

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public UserDaoImpl(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }


    @Override
    public void create(User user) {
        jdbcTemplate.update("insert into users(name, email) values(?,?)", user.getEmail(), user.getEmail());
    }

    @Override
    public List<User> findAll() {
        return jdbcTemplate.query("select u.id as u_id, u.name as u_name, u.email as u_email," +
                "a.id as a_id, a.user_id as a_user_id, a.city as a_city, a.street as a_street, a.postal_code as a_postal_code " +
                "from users u left join addresses a on u.id = a.user_id", usersResultSetExtractor);
    }

    @Override
    public User findById(int id) {
        var users = jdbcTemplate.query("select u.id as u_id, u.name as u_name, u.email as u_email," +
                "a.id as a_id, a.user_id as a_user_id, a.city as a_city, a.street as a_street, a.postal_code as a_postal_code " +
                "from users u left join addresses a on u.id = a.user_id where u.id = ?", usersResultSetExtractor, id);

        if(users == null || users.isEmpty())
            return null;

        if (users.size() > 1)
            throw new RuntimeException("Find more than one user for id = " + id + ". Check your database");

        return users.getFirst();
    }

    @Override
    public void delete(User user) {
        jdbcTemplate.update("delete from users where id = ?", user.getId());
    }

    @Override
    public void update(User user) {
        jdbcTemplate.update("update users set name = ?, email = ? where id = ?", user.getName(), user.getEmail(), user.getId());
    }

    @Override
    public void create(List<User> users) {
        jdbcTemplate.batchUpdate("insert into users(name, email) values(?,?)", new BatchPreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps, int i) throws SQLException {
                var user = users.get(i);
                ps.setString(1, user.getName());
                ps.setString(2, user.getEmail());
            }

            @Override
            public int getBatchSize() {
                return users.size();
            }
        });
    }
}
