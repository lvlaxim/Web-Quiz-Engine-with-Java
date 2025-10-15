package api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Set;

public record AnswerCheckRequest(
        @JsonProperty("answer")
        Set<Integer> answerIds
) {
    public AnswerCheckRequest {
        if (answerIds == null) {
            answerIds = Set.of();
        }
    }
}
