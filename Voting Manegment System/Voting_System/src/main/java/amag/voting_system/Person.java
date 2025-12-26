package amag.voting_system;

public class Person {

    private String name;
    private String gender;

    public Person(String name, String gender) {
        this.name = name;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public void vote(String party) {
        System.out.println(name + " voted.");
    }
}

class Voter extends Person {

     int nid;  

    public Voter(String name, String gender, int nid) {
        super(name, gender);
        this.nid = nid;
    }

    // Getter for nid
    public int getNid() {
        return nid;
    }

    // Overriding vote() method - Polymorphism
    @Override
    public void vote(String party) {
        System.out.println(getName() + " voted for " + party);
    }
}

class Candidate {
   final private String partyName;  
    private int votes = 0;

    public Candidate(String partyName) {
        this.partyName = partyName;
    }

    public void addVote() {
        votes++;
    }

    // Getter for votes
    public int getVotes() {
        return votes;
    }

    // Getter for partyName
    public String getPartyName() {
        return partyName;
    }
}
