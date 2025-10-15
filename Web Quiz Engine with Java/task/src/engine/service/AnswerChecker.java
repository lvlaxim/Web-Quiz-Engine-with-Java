package engine.service;

import api.dto.AnswerCheckResponse;
import engine.model.Quiz;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AnswerChecker {

    public AnswerCheckResponse verifyAnswer(Quiz quiz, Set<Integer> answerIds) {
        Set<Integer> rightAnswerIds = quiz.getRightAnswerIds();
        if (answerIds.equals(rightAnswerIds)) {
            return new AnswerCheckResponse(true, "Congratulations, you're right!");
        } else {
            return new AnswerCheckResponse(false, "Wrong answer! Please, try again.");
        }
    }

}
