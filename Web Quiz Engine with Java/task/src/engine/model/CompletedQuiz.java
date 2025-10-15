package engine.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "completed_quizzes")
public class CompletedQuiz {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @JsonIgnore
    private Integer id;

    @JsonIgnore
    private String username;

    @JsonProperty("id")
    private Integer quizId;

    private LocalDateTime completedAt;

    public CompletedQuiz() {
        // JPA требует protected/public конструктор без аргументов
    }

    public CompletedQuiz(String username, Integer quizId) {
        this.username = username;
        this.quizId = quizId;
        this.completedAt = LocalDateTime.now();
    }

    // --- Getters ---
    public Integer getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public Integer getQuizId() {
        return quizId;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }
}
