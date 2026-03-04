package ForoHub.Domain.Topic;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity(name = "Topic")
@Table(name = "topics")
@AllArgsConstructor
@NoArgsConstructor
public class Topic {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;
    String title;
    String message;
    LocalDateTime creation_date;
    boolean status = true;
    Long id_user;
    Long id_course;

    public Topic(TopicControllerDTO topic) {

        this.creation_date = topic.creation_date();
        this.id_course = topic.id_course();
        this.id_user = topic.id_user();
        this.message = topic.message();
        this.title = topic.title();
    }

    public void update(ListTopicsDTO topic) {
        this.title = topic.title();
        this.message = topic.message();
    }

    public void delete() {
        status = false;
    }
}
