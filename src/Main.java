public class Main {
    public static void main(String[] args) {
        VotingMachine votmach = new VotingMachine();
        votmach.voteForDemocrat();
        votmach.voteForDemocrat();
        votmach.voteForRepublican();
        System.out.println("Количество голосов демократов " + votmach.getDemocratVotes());
        System.out.println("Количество голосов республиканцев " + votmach.getRepublicanVotes());
        votmach.clear();
        System.out.println("Чистка голосов");
        System.out.println("Количество голосов демократов " + votmach.getDemocratVotes());
        System.out.println("Количество голосов республиканцев " + votmach.getRepublicanVotes());
    }
}