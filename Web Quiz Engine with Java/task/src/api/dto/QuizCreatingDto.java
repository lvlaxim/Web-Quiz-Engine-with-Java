package api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.Set;

public record QuizCreatingDto(
        @NotBlank String title,
        @NotBlank String text,
        @NotNull @Size(min = 2) List<String> options,
        Set<Integer> answer
) {
    public QuizCreatingDto {
        if (answer == null) {
            answer = Set.of();
        }
    }
}
