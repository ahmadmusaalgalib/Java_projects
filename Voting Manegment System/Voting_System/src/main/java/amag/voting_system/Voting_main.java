package amag.voting_system;

import java.util.*;

public class Voting_main {

    private static final Map<String, Candidate> candidates = new HashMap<>();
    private static final Set<Integer> votedNIDs = new HashSet<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialize custom parties
        candidates.put("Awami League (AL)", new Candidate("Awami League (AL)"));
        candidates.put("Bangladesh Nationalist Party (BNP)", new Candidate("Bangladesh Nationalist Party (BNP)"));
        candidates.put("Jatiya Party(JP)", new Candidate("Jatiya Party(JP)"));
        candidates.put("Jamaat-e-Islami(JI)", new Candidate("Jamaat-e-Islami(JI)"));

        System.out.println("---- Welcome to Voting System ----");

        while (true) {
            System.out.println("\n1. Vote");
            System.out.println("2. Show Results");
            System.out.println("3. Exit");
            System.out.print("Choose Option: ");

            String optionInput = scanner.nextLine();
            if (!optionInput.matches("\\d+")) {
                System.out.println("Invalid option. Must be a number.");
                continue;
            }

            int opt = Integer.parseInt(optionInput);

            switch (opt) {
                    case 1 -> {
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine().trim();
                        if (!name.matches("[a-zA-Z]+")) {
                            System.out.println("Name must contain only alphabets.");
                            break;
                        }
                        
                        System.out.print("Enter NID Number: ");
                        String nidInput = scanner.nextLine();
                        
                        if (!nidInput.matches("\\d+")) {
                            System.out.println("Invalid NID. Must be a number.");
                            break;
                        }
                        
                        int nid = Integer.parseInt(nidInput);
                        
                        if (votedNIDs.contains(nid)) {
                            System.out.println("You have already voted!");
                            break;
                        }
                        
                        System.out.print("Enter Gender (Male/Female/Other): ");
                        String gender = scanner.nextLine();
                        
                        System.out.println("Select Party to Vote:");
                        List<String> partyList = new ArrayList<>(candidates.keySet());
                        for (int i = 0; i < partyList.size(); i++) {
                            System.out.println((i + 1) + " " + partyList.get(i));
                        }
                        
                        System.out.print("Enter party number: ");
                        String partyInput = scanner.nextLine();
                        if (!partyInput.matches("\\d+")) {
                            System.out.println("Invalid input. Must be a number.");
                            break;
                        }
                        
                        int choice = Integer.parseInt(partyInput);
                        if (choice >= 1 && choice <= partyList.size()) {
                            String selectedParty = partyList.get(choice - 1);
                            Voter voter = new Voter(name, gender, nid);
                            voter.vote(selectedParty);
                            candidates.get(selectedParty).addVote();
                            votedNIDs.add(nid);
                            System.out.println("Vote recorded successfully!");
                        } else {
                            System.out.println("Invalid party choice.");
                        }
                }


                    case 2 -> {
                        System.out.println("\n--- Voting Results ---");
                        int maxVotes = -1;
                        List<String> winners = new ArrayList<>();

                        for (Candidate c : candidates.values()) {
                            System.out.println(c.getPartyName() + ": " + c.getVotes() + " vote(s)");

                            if (c.getVotes() > maxVotes) {
                                maxVotes = c.getVotes();
                                winners.clear();
                                winners.add(c.getPartyName());
                            } else if (c.getVotes() == maxVotes) {
                                winners.add(c.getPartyName());
                            }
                        }

                        if (winners.size() == 1) {
                            System.out.println("The Winner party is: ------- " + winners.get(0) + " --------");
                        } else {
                            System.out.println("It's a draw between the following parties:");
                            for (String party : winners) {
                                System.out.println("- " + party);
                            }
                        }
                }

                    case 3 -> {
                        System.out.println("Thank you for using the Voting System.");
                        scanner.close();
                        return;
                }

                    default -> System.out.println("Invalid option.");
              }
        }
    }
}
