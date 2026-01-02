package cvg.app.poll.exception;

public class PollNotFoundException extends RuntimeException {
    public PollNotFoundException(long id) {
        super("Poll with id " + id + " not found");
    }
}
