package engine.model;

import jakarta.persistence.*;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "quizzes")
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private String text;

    @Column(name = "option_value")
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "quiz_options", joinColumns = @JoinColumn(name = "quiz_id"))
    @Fetch(value = FetchMode.SUBSELECT)
    private List<String> options = new ArrayList<>();

    @Column(name = "answer_id")
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "quiz_right_answers", joinColumns = @JoinColumn(name = "quiz_id"))
    @Fetch(value = FetchMode.SUBSELECT)
    private Set<Integer> rightAnswerIds = new HashSet<>();

    protected Quiz() {
        // JPA требует protected/public конструктор без аргументов
    }

    public Quiz(String title, String author, String text, List<String> options, Set<Integer> rightAnswerIds) {
        this.title = title;
        this.author = author;
        this.text = text;
        this.options = options;
        this.rightAnswerIds = rightAnswerIds;
    }

    // getters / setters
    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getText() {
        return text;
    }

    public List<String> getOptions() {
        return options;
    }

    public Set<Integer> getRightAnswerIds() {
        return rightAnswerIds;
    }
}

