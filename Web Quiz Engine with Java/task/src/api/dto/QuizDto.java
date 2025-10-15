package api.dto;

import java.util.List;

public record QuizDto(
        Integer id,
        String title,
        String text,
        List<String> options) {
}
