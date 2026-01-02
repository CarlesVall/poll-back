package cvg.app.poll.services;

import cvg.app.poll.dto.PollDTO;
import cvg.app.poll.dto.PollMapper;
import cvg.app.poll.model.Poll;
import cvg.app.poll.model.PollOption;
import cvg.app.poll.model.PollOptionId;
import cvg.app.poll.repository.PollOptionRepository;
import cvg.app.poll.repository.PollRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PollService {

    private final PollRepository pollRepository;
    private final PollOptionRepository pollOptionRepository;
    private final PollMapper pollMapper;

    @Autowired
    public PollService(PollRepository pollRepository, PollOptionRepository pollOptionRepository, PollMapper pollMapper) {
        this.pollRepository = pollRepository;
        this.pollOptionRepository = pollOptionRepository;
        this.pollMapper = pollMapper;
    }

    @Transactional
    public Poll createPoll(Poll poll) {
        Poll saved = pollRepository.save(new Poll(poll.getQuestion()));

        List<PollOption> options = new ArrayList<>();

        for (PollOption opt : poll.getOptions()) {
            PollOptionId id = new PollOptionId(saved.getId(), opt.getId().getVoteOption());

            PollOption newOption = new PollOption();
            newOption.setId(id);
            newOption.setPoll(saved);
            newOption.setVoteCount(0L);

            options.add(newOption);
        }
        saved.setOptions(options);

        return pollRepository.save(saved);
    }

    public void deletePollById(long id) {
        Optional<Poll> poll = pollRepository.findById(id);
        poll.ifPresent(pollRepository::delete);
    }

    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    public Optional<Poll> getPollById(long id) {
        return pollRepository.findById(id);
    }

    @Transactional
    public void vote(PollOptionId vote) {
        pollOptionRepository.incrementVote(vote.getPollId(), vote.getVoteOption());
    }

    public PollDTO toDTO(Poll poll) {
        return pollMapper.pollToPollDTO(poll);
    }

    public List<PollDTO> toDTOs(List<Poll> polls) {
        return pollMapper.pollsToPollDTOs(polls);
    }
}
