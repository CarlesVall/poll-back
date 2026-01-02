package cvg.app.poll.dto;

import cvg.app.poll.model.Poll;
import cvg.app.poll.model.PollOption;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PollMapper {

    public List<PollDTO> pollsToPollDTOs(List<Poll> polls) {
        List<PollDTO> pollDTOs = new ArrayList<>();
        for (Poll poll : polls) {
            PollDTO pollDTO = pollToPollDTO(poll);
            pollDTOs.add(pollDTO);
        }
        return pollDTOs;
    }

    public PollDTO pollToPollDTO(Poll poll) {
        List<PollOptionDTO> optionsDTO = poll.getOptions()
                .stream()
                .map(this::pollOptionToPollOptionDTO).toList();

        return new PollDTO(poll.getId(), poll.getQuestion(), optionsDTO);
    }

    public PollOptionDTO pollOptionToPollOptionDTO(PollOption pollOption) {
        String voteOption = pollOption.getId().getVoteOption();
        long voteCount = pollOption.getVoteCount();
        return new PollOptionDTO(voteOption, voteCount);
    }

}
