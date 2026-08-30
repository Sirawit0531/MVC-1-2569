
public class Ballot {

    private Candidate[] sequence;
    private Ballot_Status status;
    private Voter voter;

    public Ballot(Candidate[] sequence, Ballot_Status status, Voter voter) {
        this.sequence = sequence;
        this.status = status;
        this.voter = voter;
    }

    public Ballot_Status getStatus() {
        return this.status;
    }

    public Candidate[] getSequence() {
        return this.sequence;
    }
}
