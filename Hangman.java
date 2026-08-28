import java.util.*;
public class Hangman
{
    
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);

        int choice=0;
        String word="";

        String[] easy = {
            "cat", "dog", "sun", "book", "fish",
            "tree", "house", "apple", "chair", "school",
            "water", "phone", "happy", "green", "pizza"
        };

        String[] medium = {
            "computer", "elephant", "football", "mountain", "library",
            "sandwich", "birthday", "airplane", "dinosaur", "umbrella",
            "hospital", "chocolate", "keyboard", "rainbow", "adventure"
        };

        String[] hard = {
            "jazz", "rhythm", "quartz", "awkward", "oxygen",
            "knapsack", "xylophone", "jellyfish", "zigzag", "whiskey",
            "crypt", "vortex", "fjord", "pneumonia", "mnemonic"
        };
       System.out.println("Welcome to Hangman v1.0");
        System.out.println("Choose the difficulty level:\n1.Easy\n2.Medium\n3.Hard");
        while(true)
        {
            
            choice=sc.nextInt();

            if(choice==1)
            {
                word=easy[(int)(Math.random()*easy.length)];
                break;
            }
            else if(choice==2)
            {
                word=medium[(int)(Math.random()*medium.length)];
                break;
            }
            else if(choice==3)
            {
                word=hard[(int)(Math.random()*hard.length)];
                break;
            }
            else
            {
                System.out.println("Invalid choice");

                System.out.println("Try entering again");
            }
        }

        String ans="";
        String guess="";
        char letter='\u0000';

        for(int i=0;i<word.length();i++)
        {
            ans=ans+"_";
        }

        System.out.println(ans);
        System.out.println("You have 5 chances to guess the word");

        for(int i=5;i>0;)
        {
            System.out.println("Choose if you want to guess a letter or a word:\n1.Letter\n2.Word");
            int choice1=sc.nextInt();

            if (choice1==1)
            {
                System.out.println("Enter the letter to guess:");
                letter=sc.next().charAt(0);

                String newans="";
                boolean found=false;

                for(int j=0;j<word.length();j++)
                {
                    letter=Character.toLowerCase(letter);

                    if(letter==word.charAt(j))
                    {
                        newans=newans+letter;
                        found=true;
                    }
                    else
                        newans=newans+ans.charAt(j);
                }

                ans=newans;

                if(found==true)
                {
                    System.out.println("Correct!");

                }
                else
                {
                    System.out.println("The Letter isn't in the word");
                    i--;
                }
            }

            else if (choice1==2)
            {
                System.out.println("Enter the word to guess:");
                guess=sc.next();

                if(guess.equalsIgnoreCase(word))
                {
                    System.out.println("You guessed the word correctly");
                    System.out.println("Congratulations! You won the game");
                    System.exit(0);
                }
                else
                {
                    System.out.println("You guessed the word incorrectly");
                    i--;
                }
            }

            else
            {
                System.out.println("Invalid choice");
                continue;
            }

            
                if(ans.equalsIgnoreCase(word))
                {
                    System.out.println("You guesssed the word corrrectly");
                    System.out.println("Congrats");
                    System.exit(0);
                }

            System.out.println(ans);
            System.out.println("You have "+i+" chances left");
        }

        System.out.println("GAME OVER");
        System.out.println("Better luck next time");
        System.out.println("The word was:"+word);
        sc.close();
    }
}