package engine.mapper;

import api.dto.QuizCreatingDto;
import api.dto.QuizDto;
import engine.model.Quiz;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizMapper {

    public Quiz toModel(QuizCreatingDto quizCreatingDto, String username) {
        return new Quiz(
                quizCreatingDto.title(),
                username,
                quizCreatingDto.text(),
                quizCreatingDto.options(),
                quizCreatingDto.answer()
        );
    }

    public QuizDto toDto(Quiz quiz) {
        if (quiz == null) {
            return null;
        }
        return new QuizDto(quiz.getId(), quiz.getTitle(), quiz.getText(), quiz.getOptions());
    }

    public Page<QuizDto> toDto(Page<Quiz> quizzesPage) {
        return quizzesPage.map(this::toDto);
    }
}
