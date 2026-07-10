package controller;

import entity.Todo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import repository.TodoRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/todos")
public class TodoController {
    private final TodoRepository repo;

    public TodoController(TodoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("todos", repo.findAll());
        return "frontend/todo-list";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public String add(@RequestParam("title") String title, @RequestParam("priority") String priority) {
        Todo todo = new Todo();
        todo.setTitle(title);
        todo.setPriority(priority);
        todo.setCreated_at(LocalDateTime.now());
        repo.save(todo);
        return "redirect:/todos";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/update/{id}")
    public String updatePage(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("todo", repo.findById(id));
        return "frontend/todo-update";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/update")
    public String update(@RequestParam("id") Integer id, @RequestParam("title") String title,
                         @RequestParam("priority") String priority) {
        repo.updateTodo(id, title, priority);
        return "redirect:/todos";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        repo.deleteTodo(id);
        return "redirect:/todos";
    }
    @PostMapping("/upload/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String upload(@PathVariable("id") Long id,@RequestParam("file") MultipartFile file) throws IOException {
        Path path = Path.of("C:/Users/user/Downloads/",file.getOriginalFilename());
        Files.copy(file.getInputStream(),path, StandardCopyOption.REPLACE_EXISTING);
        return "redirect:/todos";
    }
}