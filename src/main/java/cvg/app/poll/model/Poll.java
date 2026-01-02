package cvg.app.poll.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@JsonPropertyOrder({"id", "question", "options"})
public class Poll {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String question;

    @OneToMany(mappedBy = "poll", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PollOption> options = new ArrayList<>();

    public PollOption getOption(int optionIndex){
        if (optionIndex >= options.size() || optionIndex < 0) {
            throw new IllegalArgumentException("Invalid option index");
        }
        return options.get(optionIndex);
    }

    public Poll (String question){
        this.question = question;
    }
}
