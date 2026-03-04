package ForoHub.Domain.Controllers;

import ForoHub.Domain.Topic.ListTopicsDTO;
import ForoHub.Domain.Topic.Topic;
import ForoHub.Domain.Topic.TopicControllerDTO;
import ForoHub.Domain.Topic.TopicRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/topics")
@RestController
public class TopicController {

    @Autowired
    TopicRepository topicRepository;

    @Transactional
    @PostMapping
    public ResponseEntity addTopic(@RequestBody @Valid TopicControllerDTO topic) {

       var respond = topicRepository.save(new Topic(topic));

        return ResponseEntity.ok().body(topic);
    }

    @GetMapping
            public  ResponseEntity listTopics(){

        List<ListTopicsDTO> topics = topicRepository.findAllByStatusTrue().stream().map(t -> new ListTopicsDTO(t)).toList();
        return ResponseEntity.ok().body(topics);
    }

    @GetMapping("/{id}")
    public  ResponseEntity getTopic(@PathVariable("id") Long id){


        var topic = new ListTopicsDTO(topicRepository.findByIdAndStatusTrue(id));
       // System.out.println(topic);
        return ResponseEntity.ok().body(topic);

    }

    @Transactional
    @PutMapping("/{id}")
    public  ResponseEntity putTopic(@PathVariable("id") Long id, @RequestBody ListTopicsDTO topic ){

        var putTopic = topicRepository.findById(id).get();

        putTopic.update(topic);


        return ResponseEntity.ok().body(new ListTopicsDTO(putTopic));
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity deleteTopic(@PathVariable("id") Long id){

        var topic = topicRepository.findById(id).get();
        topic.delete();

        return  ResponseEntity.ok().build();
    }

}
