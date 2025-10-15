package engine.service;

import engine.model.CompletedQuiz;
import engine.repository.CompletedQuizRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class CompletedQuizService {

    private final CompletedQuizRepository completedQuizRepository;


    public CompletedQuizService(CompletedQuizRepository completedQuizRepository) {
        this.completedQuizRepository = completedQuizRepository;
    }

    public void add(CompletedQuiz completedQuiz) {
        completedQuizRepository.save(completedQuiz);
    }

    public Page<CompletedQuiz> getAllForUser(UserDetails userDetails, Integer pageNumber) {
        String username = userDetails.getUsername();
        PageRequest pageRequest = PageRequest.of(pageNumber, 10);
        return completedQuizRepository.findAllByUsernameOrderByCompletedAtDesc(username, pageRequest);
    }
}
