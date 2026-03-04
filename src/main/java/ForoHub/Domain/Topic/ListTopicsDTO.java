package ForoHub.Domain.Topic;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.LocalDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ListTopicsDTO(
        String title,
        String message,
        LocalDateTime creation_date,
        Boolean status,
        Long id_user,
        Long id_course) {

    public ListTopicsDTO(Topic t) {

        this(t.title, t.message, t.creation_date, t.status, t.id_user, t.id_course);
    }

}
