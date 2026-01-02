package cvg.app.poll.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@Table(name ="poll_options")
public class PollOption {
    @EmbeddedId
    private PollOptionId id;

    @Column(name = "vote_count")
    private Long voteCount = 0L;

    @MapsId("pollId")
    @ManyToOne
    @JoinColumn(name = "poll_id")
    private Poll poll;
}
