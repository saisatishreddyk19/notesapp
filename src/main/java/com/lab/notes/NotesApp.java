package com.lab.notes;

import java.util.List;
import java.util.Map;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class NotesApp implements CommandLineRunner {

    private final JdbcTemplate db;

    public NotesApp(JdbcTemplate db) {
        this.db = db;
    }

    public static void main(String[] args) {
        SpringApplication.run(NotesApp.class, args);
    }

    @Override
    public void run(String... args) {
        db.execute("CREATE TABLE IF NOT EXISTS notes ("
                 + "id INT AUTO_INCREMENT PRIMARY KEY, "
                 + "text VARCHAR(200), "
                 + "created TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
    }

    @GetMapping("/health")
    public String health() {
        return "app tier OK";
    }

    @PostMapping("/notes")
    public String add(@RequestParam String text) {
        db.update("INSERT INTO notes (text) VALUES (?)", text);
        return "saved";
    }

    @GetMapping("/notes")
    public List<Map<String, Object>> list() {
        return db.queryForList("SELECT id, text, created FROM notes ORDER BY id");
    }
}
