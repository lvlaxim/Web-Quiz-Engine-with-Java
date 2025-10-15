package engine.service;

import api.dto.AnswerCheckRequest;
import api.dto.AnswerCheckResponse;
import api.dto.QuizCreatingDto;
import api.dto.QuizDto;
import engine.mapper.QuizMapper;
import engine.model.CompletedQuiz;
import engine.model.Quiz;
import engine.repository.QuizRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class QuizService {

    private final QuizRepository quizRepository;
    private final QuizMapper quizMapper;
    private final AnswerChecker answerChecker;
    private final CompletedQuizService completedQuizService;

    public QuizService(QuizRepository quizRepository, QuizMapper quizMapper, AnswerChecker answerChecker, CompletedQuizService completedQuizService) {
        this.quizRepository = quizRepository;
        this.quizMapper = quizMapper;
        this.answerChecker = answerChecker;
        this.completedQuizService = completedQuizService;
    }

    public QuizDto add(QuizCreatingDto quizCreatingDto, UserDetails userDetails) {
        String username = userDetails.getUsername();
        Quiz quiz = quizMapper.toModel(quizCreatingDto, username);
        Quiz savedQuiz = quizRepository.save(quiz);
        return quizMapper.toDto(savedQuiz);
    }

    public Page<QuizDto> getAll(Integer pageNumber) {
        Page<Quiz> quizzes = quizRepository.findAll(PageRequest.of(pageNumber, 10));
        return quizMapper.toDto(quizzes);
    }

    public QuizDto getById(Integer id) {
        Optional<Quiz> quiz = quizRepository.findById(id);
        return quizMapper.toDto(quiz.orElse(null));
    }

    @Transactional
    public AnswerCheckResponse checkAnswerForQuiz(Integer quizId, AnswerCheckRequest answerCheckRequest, UserDetails userDetails) {
        Optional<Quiz> quiz = quizRepository.findById(quizId);
        if (quiz.isEmpty()) {
            return null;
        }
        AnswerCheckResponse answerCheckResponse = answerChecker.verifyAnswer(quiz.orElse(null), answerCheckRequest.answerIds());
        if (answerCheckResponse.success()) {
            String username = userDetails.getUsername();
            completedQuizService.add(new CompletedQuiz(username, quizId));
        }
        return answerCheckResponse;
    }


    @Transactional
    public void delete(Integer id, UserDetails userDetails) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));
        if (!quiz.getAuthor().equals(userDetails.getUsername())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not allowed to delete this quiz");
        }
        quizRepository.delete(quiz);
    }
}
