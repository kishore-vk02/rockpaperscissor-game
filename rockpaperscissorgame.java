import java.util.*;
public class rockpaperscissorgame
{
    public static void main(String[]args)
    {
    Scanner sc = new Scanner(System.in);
    int random = (int)(Math.random()*3);
    String choice = "";
    if(random == 0)
    {
        choice = "rock";
    }
    else if(random == 1)
    {
        choice = "paper";
    }
    else
    {
        choice = "scissors";
    }
    System.out.println("Enter rock, paper, or scissors");
    String user = sc.nextLine();
    user = user.toLowerCase();
    if(user.equals(choice))
    {
    System.out.println("It's a tie!");
    }
    else if((user.equals("rock") && choice.equals("scissors")) || 
    (user.equals("paper") && choice.equals("rock")) || 
    (user.equals("scissors") && choice.equals("paper")))
    {
      System.out.println("You win!");
    }
    else
    {
      System.out.println("You lose! The computer chose " + choice);
    }
    sc.close();
    }
}
