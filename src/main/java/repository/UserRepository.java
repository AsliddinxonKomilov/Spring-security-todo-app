package repository;

import entity.User;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import utility.Roles;

import java.util.ArrayList;

@Repository
public class UserRepository {
    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(User user) {
        String sql = "INSERT INTO users (login, password, created_at, roles) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                user.getLogin(),
                user.getPassword(),
                user.getCreated_at(),
                user.getRole().name()
        );
    }

    public User findByLogin(String login) {
        String sql = "SELECT * FROM users WHERE login = ?";
        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> User.builder()
                    .id(rs.getInt("id"))
                    .login(rs.getString("login"))
                    .password(rs.getString("password"))
                    .created_at(rs.getTimestamp("created_at").toLocalDateTime())
                    .role(Roles.valueOf(rs.getString("roles")))
                    .build(), login);
        } catch (EmptyResultDataAccessException e) {
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}