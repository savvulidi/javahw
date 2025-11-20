public class VotingMachine {
    private int democratVote;
    private int republicanVote;

    public VotingMachine() {
        clear();
    }

    public void clear() {
        democratVote = 0;
        republicanVote = 0;
    }

    public void voteForRepublican() {
        republicanVote = republicanVote + 1;
    }

    public void voteForDemocrat() {
        democratVote = democratVote + 1;
    }

    public int getRepublicanVotes() {
        return republicanVote;
    }

    public int getDemocratVotes() {
        return democratVote;
    }
}