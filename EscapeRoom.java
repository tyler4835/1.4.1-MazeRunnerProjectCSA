/*
 * Problem 1: Escape Room
 *
 * V1.0
 * 10/10/2019
 * Copyright(c) 2019 PLTW to present. All rights reserved
 */
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
    public static void main(String[] args)
    {
        // welcome message
        System.out.println("Welcome to EscapeRoom!");
        System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
        System.out.println("pick up all the prizes.\n");

        GameGUI game = new GameGUI();
        game.createBoard();

        // size of move
        int m = 60;

        int score = 0;

        Scanner in = new Scanner(System.in);

        // set up game
        boolean play = true;
        System.out.println("Valid commands:");
        System.out.println("right (r), left (l), up (u), down (d)");
        System.out.println("jump right (jr), jump left (jl), jump up (ju), jump down (jd)");
        System.out.println("pickup (p), trap (spring), replay, help (?), quit (q)");    
        while (play)
        {
            // get user command
            System.out.print("Enter command: ");
            String input = in.nextLine().trim().toLowerCase();

            // process game commands
            if (input.equals("right") || input.equals("r"))
            {
                score++;
                score += game.movePlayer(m, 0);
            }
            else if (input.equals("left") || input.equals("l"))
            {
                score++;
                score += game.movePlayer(-m, 0);
            }
            else if (input.equals("up") || input.equals("u"))
            {
                score++;
                score += game.movePlayer(0, -m);
            }
            else if (input.equals("down") || input.equals("d"))
            {
                score++;
                score += game.movePlayer(0, m);
            }
            // jump over one space in the selected direction
            else if (input.equals("jump") || input.equals("jr"))
            {
                score++;
                score += game.movePlayer(2 * m, 0);
            }
            else if (input.equals("jl") || input.equals("jumpleft"))
            {
                score++;
                score += game.movePlayer(-2 * m, 0);
            }
            else if (input.equals("ju") || input.equals("jumpup"))
            {
                score++;
                score += game.movePlayer(0, -2 * m);
            }
            else if (input.equals("jd") || input.equals("jumpdown"))
            {
                score++;
                score += game.movePlayer(0, 2 * m);
            }
            // pick up a prize at the player's current location
            else if (input.equals("pickup") || input.equals("p"))
            {
                score += game.pickupPrize();
            }
            // check for a trap at the player's current location and spring it
            else if (input.equals("trap") || input.equals("spring"))
            {
                if (game.isTrap(0, 0))
                {
                    System.out.println("A trap is here. Springing it now.");
                }
                else
                {
                    System.out.println("There is no trap here.");
                }
                score += game.springTrap(0, 0);
            }
            // display the valid commands without changing the score
            else if (input.equals("help") || input.equals("?"))
            {
                System.out.println("Valid commands:");
                System.out.println("right (r), left (l), up (u), down (d)");
                System.out.println("jump right (jr), jump left (jl), jump up (ju), jump down (jd)");
                System.out.println("pickup (p), trap (spring), replay, help (?), quit (q)");
            }
            // show the score and number of steps, then reset the board
            else if (input.equals("replay"))
            {
                System.out.println("Current score: " + score);
                System.out.println("Steps taken: " + game.getSteps());
                score += game.replay();
            }
            // quit the game loop
            else if (input.equals("quit") || input.equals("q"))
            {
                play = false;
            }
            // deduct a point for an unrecognized command
            else
            {
                System.out.println("Invalid command. One point deducted.");
                score--;
            }

            System.out.println("Current score: " + score);
        }

        // end the game and apply the end-game score or penalty
        score += game.endGame();

        System.out.println("Final score: " + score);
        System.out.println("Steps: " + game.getSteps());
    }
}
