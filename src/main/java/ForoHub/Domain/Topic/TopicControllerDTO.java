package ForoHub.Domain.Topic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record TopicControllerDTO(
        @NotBlank String title,
        @NotBlank String message,
        @NotNull  LocalDateTime creation_date,
        @NotNull Long id_user,
        @NotNull Long id_course
) {
}
