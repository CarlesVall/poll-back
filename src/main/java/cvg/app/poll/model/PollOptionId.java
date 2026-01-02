package cvg.app.poll.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class PollOptionId implements Serializable {
    @Column(name = "poll_id")
    private Long pollId;
    @Column(name = "vote_option")
    private String voteOption;
}
