package api.controller;

import api.dto.AnswerCheckRequest;
import api.dto.AnswerCheckResponse;
import api.dto.QuizCreatingDto;
import api.dto.QuizDto;
import engine.model.CompletedQuiz;
import engine.service.CompletedQuizService;
import engine.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.ResponseEntity.notFound;
import static org.springframework.http.ResponseEntity.ok;

@RestController
public class QuizController {

    private final QuizService quizService;
    private final CompletedQuizService completedQuizService;

    public QuizController(QuizService quizService, CompletedQuizService completedQuizService) {
        this.quizService = quizService;
        this.completedQuizService = completedQuizService;
    }

    @PostMapping("/api/quizzes")
    public QuizDto addQuiz(
            @RequestBody @Valid QuizCreatingDto quiz,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        return quizService.add(quiz, userDetails);
    }

    @GetMapping("/api/quizzes")
    public Page<QuizDto> getAllQuizzes(Integer page) {
        return quizService.getAll(page);
    }

    @GetMapping("/api/quizzes/{id}")
    public ResponseEntity<QuizDto> getQuiz(@PathVariable Integer id) {
        QuizDto quiz = quizService.getById(id);
        return quiz == null ?
                notFound().build() :
                ok(quiz);
    }

    @PostMapping("/api/quizzes/{id}/solve")
    public ResponseEntity<AnswerCheckResponse> checkAnswer(
            @PathVariable("id") Integer quizId,
            @RequestBody AnswerCheckRequest answerCheckRequest,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        AnswerCheckResponse answerCheckResponse = quizService.checkAnswerForQuiz(quizId, answerCheckRequest, userDetails);
        return answerCheckResponse == null ?
                notFound().build() :
                ok(answerCheckResponse);
    }

    @DeleteMapping("/api/quizzes/{id}")
    public ResponseEntity<Void> deleteQuiz(
            @PathVariable("id") Integer quizId,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        quizService.delete(quizId, userDetails);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/api/quizzes/completed")
    public Page<CompletedQuiz> getAllCompletedQuizzes(Integer page, @AuthenticationPrincipal UserDetails userDetails) {
        return completedQuizService.getAllForUser(userDetails, page);
    }

}
