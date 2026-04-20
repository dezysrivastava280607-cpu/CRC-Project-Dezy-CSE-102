import java.util.*;

public class RockPaperScissor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String options[] = {"rock", "paper", "scissors"};

        // User input
        System.out.print("Enter your choice (rock/paper/scissors): ");
        String user = sc.next().toLowerCase();

        // Computer choice
        int index = (int)(Math.random() * 3);
        String comp = options[index];

        System.out.println("Computer chose: " + comp);

        // Game logic using switch
        switch (user) {
            case "rock":
                if (comp.equals("scissors"))
                    System.out.println("You Win!");
                else if (comp.equals("paper"))
                    System.out.println("You Lose!");
                else
                    System.out.println("It's a Draw!");
                break;

            case "paper":
                if (comp.equals("rock"))
                    System.out.println("You Win!");
                else if (comp.equals("scissors"))
                    System.out.println("You Lose!");
                else
                    System.out.println("It's a Draw!");
                break;

            case "scissors":
                if (comp.equals("paper"))
                    System.out.println("You Win!");
                else if (comp.equals("rock"))
                    System.out.println("You Lose!");
                else
                    System.out.println("It's a Draw!");
                break;

            default:
                System.out.println("Invalid input!");
        }

        sc.close();
    }
}