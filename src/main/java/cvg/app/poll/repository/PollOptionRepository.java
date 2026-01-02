package cvg.app.poll.repository;

import cvg.app.poll.model.PollOption;
import cvg.app.poll.model.PollOptionId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PollOptionRepository extends JpaRepository<PollOption, PollOptionId> {

    @Modifying
    @Query("""
        UPDATE PollOption po
        SET po.voteCount = po.voteCount + 1
        WHERE po.id.pollId = :pollId
            AND po.id.voteOption = :voteOption
    """)
    void incrementVote(long pollId, String voteOption);
}
