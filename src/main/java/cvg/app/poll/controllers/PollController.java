package cvg.app.poll.controllers;

import cvg.app.poll.dto.PollDTO;
import cvg.app.poll.model.Poll;
import cvg.app.poll.model.PollOptionId;
import cvg.app.poll.services.PollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/polls")
@CrossOrigin(origins = "http://localhost:4200/")
public class PollController {

    private final PollService pollService;

    @Autowired
    public PollController(PollService pollService) {
        this.pollService = pollService;
    }

    @PostMapping
    public ResponseEntity<PollDTO> createPoll(@RequestBody Poll poll) {
        Poll saved = pollService.createPoll(poll);
        return ResponseEntity.ok(pollService.toDTO(saved));
    }

    @GetMapping
    public List<PollDTO> getAllPolls() {
        List<Poll> polls = pollService.getAllPolls();
        return pollService.toDTOs(polls);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PollDTO> getPollById(@PathVariable long id) {
        Optional<Poll> poll = pollService.getPollById(id);
        return poll.map(value -> ResponseEntity.ok(pollService.toDTO(value))).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePollById(@PathVariable long id) {
        pollService.deletePollById(id);
        return ResponseEntity.noContent().build();
    }
    @PostMapping("/vote")
    public void vote(@RequestBody PollOptionId vote) {
        pollService.vote(vote);
    }
}
