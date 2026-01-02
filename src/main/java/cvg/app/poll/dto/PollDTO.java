package cvg.app.poll.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PollDTO {
    private Long id;
    private String question;
    private List<PollOptionDTO> options;
}
