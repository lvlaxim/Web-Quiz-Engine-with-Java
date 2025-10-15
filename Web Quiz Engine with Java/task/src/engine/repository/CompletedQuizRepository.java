package engine.repository;

import engine.model.CompletedQuiz;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompletedQuizRepository extends JpaRepository<CompletedQuiz, Integer> {

    Page<CompletedQuiz> findAllByUsernameOrderByCompletedAtDesc(String username, Pageable pageable);

}
