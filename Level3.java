/**
 * Description: This class is a subclass of the superclass Levels. Here the user will be playing the third level of the game, 
 * which composes of them choosing their decoration items (which should align with the ones they already chose), and then
 * go to grandma's house to check their cookie number if they didn't tell the wolf where she lives, or find out that the wolf
 * got to her first, and they would then lose.
 *
 * @author (Yasmin Mahdi)
 * @version (Jan 15 2024)
 */

//import the JOptionPane from java library for user input
import javax.swing.JOptionPane;

//import random to randomize the index in the card array that will be given to the user when they click the "get card" button
import java.util.Random;

public class Level3 extends Levels
{    
    //declare a final private instance variable of type byte to hold the number of cookies needed for grandma
    //it will be set to 12
    private final byte COOKIE_NEEDED = 12;
    
    /*
     * Description: This is the default constructor for the Level3 class which will take in the player object
     * to access the required info from it. (this object will be sent around methods for use). Here the Player
     * will get an intro on the level and what they are supposed to do, then they will choose their decorating
     * utensils and if they are right they go to grandma and if wrong they fail
     *
     * @author (Yasmin Mahdi)
     * @version (January 15, 2024)
     *
     */
    public Level3(Player player, GameGUIs myGUIs)
    {                
        //output to the user instructions
        JOptionPane.showMessageDialog(null, "LEVEL 3:\nWelcome to level 3. Here you will be decorating your magnificent cookies! But first, you must choose your decorating" + 
        " utilities");
        
        //call the private helper method to ask for the decorating items - called decoratingChoices()
        decoratingChoices(player);
        
    }
    
    /*
     * Description: This is the private void method that will take user choice for decorating options and compare them to
     * the ones they chose at the start. Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 15, 2024)
     *
     */
    private void decoratingChoices(Player player)
    {
        //declare a variable of type string to hold the cookie type, icing color, and sprinkle type
        String strCookieType = "", strIcingColor = "", strSprinkleType = "";
        
        //declare a byte variable to take in the type of cookie/icing color/sprinkle type user wants from the list and save accordingly
        byte bytUserInput = -1;

        //declare a variable of type boolean to loop again if user chooses a option that doesn't exist
        boolean bolChoicesAgain = true;
        
        //runs this block while the input number isn't 1, 2, 3 - error trapping
        do
        {
            try
            {
                //ask user to choose from options
                bytUserInput = Byte.parseByte(JOptionPane.showInputDialog("Firstly the delicious icing! Do you remember which icing color you chose originally?\n1) Pink Icing" + 
                "\n2) White Icing \n3) Blue Icing"));

            }
            //catches if the number entered is over 127
            catch(Exception e)
            {
                //prints out "Please enter a number between 1-3" if the number is over 127
                JOptionPane.showMessageDialog(null, "Please enter a whole number between 1-3");
            }

            //a switch statement to save the info depending on the number the user selected
            switch(bytUserInput)
            {
                case 1: 
                {
                    //set the color icing to variable
                    strIcingColor = "Pink Icing";
                    
                    //set boolean to false to end loop
                    bolChoicesAgain = false;
                }break;
                
                case 2: 
                {
                    //set the color icing to variable
                    strIcingColor = "White Icing";
                    
                    //set boolean to false to end loop
                    bolChoicesAgain = false;
                }break;
                
                case 3:
                {    
                    //set the color icing to variable
                    strIcingColor = "Blue Icing";
                    
                    //set boolean to false to END LOOP
                    bolChoicesAgain = false;
                }break;
                
                default:
                {
                    //tells the user to enter a number between 1-3
                    JOptionPane.showMessageDialog(null, "Please enter a number between 1-3");
    
                    //set boolean to true to loop again
                    bolChoicesAgain = true;
                }break;
            }
        }while(bolChoicesAgain);
        
        //check if the icing is correct before asking them for the sprinkles, if they were wrong about the icing game over, if they are correct, tell them
        //and move on to the sprinkles.
        if(!strIcingColor.equalsIgnoreCase(player.list.getstrIcingColor()))
        {
            //tell them they were incorrect and call the exitOrRetry() method to give them an option of retrying or exiting game
            JOptionPane.showMessageDialog(null, "Sorry, your choice did not match with the one you decided on at the start of this game. You fail level 3.");
            
            //take back the coins given to user - that is saved in the bytAddedCoins variable
            player.setshrCoins((short)(player.getshrCoins()-bytAddedCoins));
            
            //call this method to give user option of exit or retry
            exitOrRetry(player);
        }
        else
        {
            //output message
            JOptionPane.showMessageDialog(null, "Nice job, your decision is correct!");
            
            //runs this block while the input number isn't 1, 2, 3 - error trapping
            do
            {
                try
                {
                    //ask user to choose option
                    bytUserInput = Byte.parseByte(JOptionPane.showInputDialog("Next, please choose the sprinkles you originally chose at the start!:\n1) Star Sprinkles" + 
                    "\n2) Circle Sprinkles \n3) Heart Sprinkles"));
    
                }
                //catches if the number entered is over 127
                catch(Exception e)
                {
                    //prints out "Please enter a number between 1-3" if the number is over 127
                    JOptionPane.showMessageDialog(null, "Please enter a whole number between 1-3");
                }
    
                //a switch statement to save info depending on the number the user selected
                switch(bytUserInput)
                {
                    case 1: 
                    {
                        //set the sprinkle type to variable
                        strSprinkleType = "Star Sprinkles";
                        
                        //set boolean to false to end loop
                        bolChoicesAgain = false;
                    }break;
                    
                    case 2: 
                    {
                        ///set the sprinkle type to variable
                        strSprinkleType = "Circle Sprinkles";
                        
                        //set boolean to false to end loop
                        bolChoicesAgain = false;
                    }break;
                    
                    case 3:
                    {    
                        //set the sprinkle type to variable
                        strSprinkleType = "Heart Sprinkles";
                        
                        //set boolean to false to END LOOP
                        bolChoicesAgain = false;
                    }break;
                    
                    default:
                    {
                        //tells the user to enter a number between 1-3
                        JOptionPane.showMessageDialog(null, "Please enter a number between 1-3");
        
                        //set boolean to true to loop again
                        bolChoicesAgain = true;
                    }break;
                }
            }while(bolChoicesAgain);
            
            //code an if statement for if the sprinkle is also correct to let them meet the wolf again by calling the method
            //wolfArrival2() if the user didn't tell the wolf where grandma lives, if they did call the grandmasHouse() method
            //to take them to grandma. But if they fail call the exitOrRetry() method
            if(strSprinkleType.equalsIgnoreCase(player.list.getstrSprinkleType()))
            {
                JOptionPane.showMessageDialog(null, "Nice! That's correct.");
                
                //code an if statement to see if the user told wolf or not. if they did, then they will go to grandma's house,
                //if they didn't they will meet wolf again
                if(player.getbolToldWolf())
                {
                    //call this method to go to grandma - wolf will meet them there..
                    grandmasHouse(player);
                }
                else
                {
                    //call this method to bring the wolf in which is an extra challenge/prize for not telling
                    wolfArrival2(player);
                    
                }
            }
            else
            {
                //tell them they were incorrect and call the exitOrRetry() method to give them an option of retrying or exiting game
                JOptionPane.showMessageDialog(null, "Sorry, your choice did not match with the one you decided on at the start of this game. You fail level 3.");
                
                //take back the coins given to user - that is saved in the bytAddedCoins variable
                player.setshrCoins((short)(player.getshrCoins()-bytAddedCoins));
                
                //call this method to give option of retry or exit
                exitOrRetry(player);
            }
        }
                
    }
    
    /*
     * Description: This is the private void method that will bring the wolf into the picture again when called. 
     * Here the wolf will play a game with user of word game and if they do it right they keep their cookies
     * if they loose they lose some number of cookies
     *
     * @author (Yasmin Mahdi)
     * @version (January 15, 2024)
     *
     */
    private void wolfArrival2(Player player)
    {
        //declare a variable of type byte to randomize the cards index that the user will pull
        byte bytRandIndex;
        
        //declare a variable of type byte final to hold the cookies lost by user
        final byte LOST_COOKIES = 5;
        
        //declare a variable of type byte final to hold the number of words that the user
        //can get to unscramble for the game
        final byte WORD_NUM = 3;   
        
        //declare a variable of type byte final to hold the number of guesses user gets
        final byte GUESS_NUM = 2;
        
        //declare a variable of type string to hold users guess
        String strUserGuess = "";
        
        //have the random number created so it can randomize a number from 0-2
        Random randWord = new Random();
        
        //declare and initialize a 2D array of type string which has WORD_NUM number of rows of scrambled words that the wolf can give the user
        //the one that they will get will be randomized so they get a different one each time they play/retry the level for interest
        //the second column of the 2D array will be the words unscrambled so I can know the answer
        String[][] scrambleWords = new String[WORD_NUM][2];
        
        //set the scrambled into the 2D array
        scrambleWords[0][0] = "PAHPY";
        scrambleWords[1][0] = "OCOKEI";
        scrambleWords[2][0] = "OTCATEG";
        
        //now set the words unscrambled into the 2D array
        scrambleWords[0][1] = "HAPPY";
        scrambleWords[1][1] = "COOKIE";
        scrambleWords[2][1] = "COTTAGE";
                
        //tell the player what the game is with the wolf
        JOptionPane.showMessageDialog(null, "As you're prepping your material you hear a rattle of the doorknob. You quickly whip your head around to see none other than Mr. Wolf... Yay! I love Mr. Wolf! Let's see what he needs this time.\n\n'Hello there lil-red! Haha can I call you that? You're hood is so vibrant! Anyways, I was wondering if I could have some more of those delicious cookies!!'\n\nUmmmm, you respond, but I am saving them for Grandma!"+
        "\n'But I am just CRAVING some more! Hm, how about this, let's play a little game.... If I win, then I get 5 of your cookies, but if you win. You can keep them all!'\n" + 
        "\n\nUhm, you ponder before responding: Okay, deal.\n\n'Alright lil-red, here's the game. I am going to give you a scrambled word and you have 2 guesses to unscramble and guess the word." + 
        " If you guess it right, then you keep all the cookies, but if you're wrong for both your chances, you loose 5 cookies!'\n\nReady? "+
        "Enter what this word is unscrambled. Click OK to see your scrambled word... \n");
        
        //randomize the word to be outputted to the user, this will give an index from 0-2
        bytRandIndex = (byte)randWord.nextInt(3);
        
        //output the word to the user from the 2D array
        JOptionPane.showMessageDialog(null, scrambleWords[bytRandIndex][0]);
        
        //code a for loop to give them two guesses
        for(byte bytGuessCount = 1; bytGuessCount<=GUESS_NUM; bytGuessCount++)
        {
            //output message to user
            strUserGuess = JOptionPane.showInputDialog("What is your guess #" + bytGuessCount);
            
            //code an if statement so if the user has not guessed it, tell them, and if they did break out of loop
            if(!strUserGuess.equalsIgnoreCase(scrambleWords[bytRandIndex][1]))
            {
                //code an if statement for if the users guess was still their first, then tell them they get another
                //otherwise they lose the said number of cookies
                if(bytGuessCount == 1)
                {
                    //output message to user
                    JOptionPane.showMessageDialog(null, "Sorry, your guess is incorrect. You get one more chance.");
                }
                else
                {
                    //output message to user and take away said number of cookies
                    JOptionPane.showMessageDialog(null, "Sorry, your guess is incorrect. You lose 5 cookies to the wolf");
                    player.setbytCookieCount((byte)(player.getbytCookieCount()-5));
                }
            }
            else
            {
                //set the bytGuessCount to 2 because the user guessed it right and doesn't need a second chance
                JOptionPane.showMessageDialog(null, "That's correct! You get to keep your cookies!");
                
                //make their guess 2 to break out of the for loop
                bytGuessCount = 2;
            }
        }
        
        //call the grandma method now
        grandmasHouse(player);
    }
       /*
     * Description: This is the private void method that will bring user to grandma's house and here the check for the required number of
     * cookies which is saved in the final variable COOKIE_NEEDED will be check to see if user passes level or not
     *
     * @author (Yasmin Mahdi)
     * @version (January 15, 2024)
     *
     */
    private void grandmasHouse(Player player)
    {
        //output message to user
        JOptionPane.showMessageDialog(null, "Now that the cookies are all done and ready. You walk to Grandma's cottage. You greet her, " + 
        "and hand her the cookies. \nGrandma begins to count the cookies, you better" + "\nhave 12 or more!");
        
        //code an if statement for if the user didnt tell wolf then count their cookie, otherwise they loose
        if(player.getbolToldWolf())
        {
            //tell them they lost
            JOptionPane.showMessageDialog(null, "Sorry, your wolf got to grandma first... you failed the level!");
            
            //take back the coins given to user - that is saved in the bytAddedCoins variable
            player.setshrCoins((short)(player.getshrCoins()-bytAddedCoins));
                
            //call method to give user option of retry or exit
            exitOrRetry(player);
        }
        else
        {
            //code an if statement for if the cookies are COOKIE_NEEDED then tell user they won and call the exitOrRetry()
            if(player.getbytCookieCount()>=COOKIE_NEEDED)
            {
                //bring their level back to 1 so they can be congratulated in the main class
                player.setbytLevel((byte)1);
            }
            else
            {
                //tell them they lost
                JOptionPane.showMessageDialog(null, "You didn't have enough cookies to satisfy Grandma! You failed the level");
                
                //take back the coins given to user - that is saved in the bytAddedCoins variable
                player.setshrCoins((short)(player.getshrCoins()-bytAddedCoins));
                
                //call method to give user option of retry or exit
                exitOrRetry(player);
            }
        }
    }
}