package repository;

import entity.Todo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;
import utility.TodoRowMapper;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class TodoRepository {
    private final JdbcTemplate jdbcTemplate;
    private final SimpleJdbcInsert simpleJdbcInsert;
    private final TodoRowMapper todoRowMapper = new TodoRowMapper();

    public TodoRepository(JdbcTemplate jdbcTemplate, DataSource dataSource) {
        this.jdbcTemplate = jdbcTemplate;
        this.simpleJdbcInsert = new SimpleJdbcInsert(dataSource)
                .withTableName("todos")
                .usingGeneratedKeyColumns("id");
    }

    public void save(Todo todo) {
        Map<String, Object> params = new HashMap<>();
        params.put("title", todo.getTitle());
        params.put("priority", todo.getPriority());
        params.put("created_at", todo.getCreated_at());
        simpleJdbcInsert.execute(params);
    }

    public List<Todo> findAll() {
        return jdbcTemplate.query("SELECT * FROM todos", todoRowMapper);
    }

    public Todo findById(Integer id) {
        return jdbcTemplate.queryForObject("SELECT * FROM todos WHERE id = ?", todoRowMapper, id);
    }

    public void updateTodo(Integer id, String title, String priority) {
        jdbcTemplate.update("UPDATE todos SET title = ?, priority = ? WHERE id = ?", title, priority, id);
    }

    public void deleteTodo(Integer id) {
        jdbcTemplate.update("DELETE FROM todos WHERE id = ?", id);
    }
}