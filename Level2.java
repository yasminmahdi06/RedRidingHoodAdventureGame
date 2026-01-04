/**
 * Description: This class is a subclass of the superclass Levels. Here the user will be playing the second level of the game, which comprises of 
 * baking the cookies in the oven.
 *
 * @author (Yasmin Mahdi)
 * @version (Jan 12, 2024)
 */

//import the JOptionPane from java library for user input
import javax.swing.JOptionPane;

public class Level2 extends Levels
{
    //declare a final private instance variable of type byte to hold the reward coins given to user for 
    //making the right decisions in the level
    private final byte REWARD_COINS = 10;

    /*
     * Description: This is the default constructor for the Level2 class which will take in the player object
     * to access the required info from it. (this object will be sent around methods for use). Here the Player
     * will get an intro on the level and what they are supposed to do, then they will begin by putting cookies
     * in the oven and watching the time to ensure they don't burn them!Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 12, 2024)
     *
     */
    public Level2(Player player, GameGUIs myGUIs)
    {
        //declare a variable of type byte to hold the users choice for clicking 1 if they want to put cookies
        //in the oven
        byte bytUserChoice = -1;

        //declare a variable of type boolean to give user choices again if they don't choose properly (error trapping)
        boolean bolChoicesAgain = false;

        //output to the user instructions
        JOptionPane.showMessageDialog(null, "LEVEL 2:\n Congratulations! You have successfully finished level 1! I'm so proud of you! But now that we've"+
        " made our cookie dough\nwe need to bake it...grandma doesn't like raw cookies (although I love cookie dough myself) 😋 ! You walk around the"
            +" forest\na bit longer to find a mini hut! In hopes to find a kitchen you enter. Luckily the door's open and a small "
            + " kitchen\nlies in front of you. You run towards it and prep the cookies on a baking tray. But for this level you must"
            + " keep track of\nthe time to ensure the cookies don't burn. The only thing grandma hates more than raw cookie dough " 
            + "is burnt cookies!!\nYikes!! Good luck!\n");

        //code a do while loop for error trapping if the user does not choose 1
        do
        {
            //runs this block while the input number is out of the range of a byte to avoid crashing code
            try
            {
                //output the time to the user so they can see it.
                bytUserChoice = Byte.parseByte(JOptionPane.showInputDialog("\nClick 1 to put the cookies in the oven. "));

            }
            //catches if the number entered is over 127
            catch(Exception e)
            {
                //prints out "Please enter a number between 1-4" if the number is over 127
                JOptionPane.showMessageDialog(null, "Please enter the whole number one (1) or two (2)");
            }

            //a switch statement to put cookies in the oven if user chose 1
            switch(bytUserChoice)
            {
                case 1: 
                {
                    //output a message to user telling them the users cookies are in the oven now
                    JOptionPane.showMessageDialog(null, "Cookies are going in! Watch the timer: ");

                    //code a for loop to loop backwards from 10, since the countdown is from 10 for the oven
                    for (int i = 10; i>=0; i--)
                    {
                        JOptionPane.showMessageDialog(null, i);
                    }

                    // Output the message after a 10-second delay
                    JOptionPane.showMessageDialog(null, "\nQUICK! Cookies are done!"); 

                    //call the method to work with taking out cookies
                    takeCookiesOut(player, myGUIs);

                }break;
                case 2: 
                {
                    //tell user that they can't do this
                    JOptionPane.showMessageDialog(null, "Oh no! You don't want to go back into your house, you're just getting started! Please choose a different direction");

                    //set boolean to true to loop the question again
                    bolChoicesAgain = true;
                }break;

                default:
                {
                    //prints out "Please enter a number between 1-4" if the number is over 127
                    JOptionPane.showMessageDialog(null, "Please enter the whole number one (1) or two (2)");

                    //set boolean to true to loop again
                    bolChoicesAgain = true;
                }break;
            }
        }while(bolChoicesAgain);

    }

    /*
     * Description: This is a private void helper method to bring the wolf into the game and ask for cookies
     * from the user and where grandma lives. Taking in the player object to access info
     * 
     * @author (Yasmin Mahdi)
     * @version (January 12, 2024)
     */
    private void wolfArrival1(Player player, GameGUIs myGUIs)
    {
        //declare a variable of type byte to hold the users choice for telling wolf or not
        byte bytChoiceTellWolf  = -1;

        //declare a variable of type boolean to help with error trapping
        boolean bolChoicesAgain = false;

        //output instruction message to user
        JOptionPane.showMessageDialog(null, "\nJust as you admire your masterpiece (as you should) you hear a sudden creak at the door." +
            " Oh no... is this goldilocks\nand the three bears all over again?! But no... instead of a bear it's just a wolf! " +
            "Yes yes and a friendly wolf it appears.\n\nWOLF: 'Hello there little one, I smelt some wonderful cookies all the way " +
            "from my little house and followed the scent here!\nMy! Did you make these all alone? They look fantastic!'\n\n" + 
            "YOU: Thank you Mr. Wolf, I spent all day finding the ingredients and baking them for my grandma!\n\nWOLF: 'Oh your " +
            "grandma? Why she must love cookies! Now where does your grandma happen to live? I have so many friends " +
            "who\nwould love to make cookies for her!'\n\nWhy this wolf just seems so kind doesn't he! Click OK to see choose if you " +
            "tell him where grandma lives or not?\n\n");

        //code a do while loop for error trapping
        do
        {
            //code a try and catch for error trapping
            try
            {
                //output a prompt to user for telling the wolf or not where grandma lives
                bytChoiceTellWolf = Byte.parseByte(JOptionPane.showInputDialog("Are you going to: \n1) Tell the wolf\n2) Ignore the question and not say"));

            }
            //catches if the number entered is over 127
            catch(Exception e)
            {
                //prints out "Please enter a number between 1-2" if the number is over 127
                JOptionPane.showMessageDialog(null, "Please enter a whole number between 1-2");
            }

            //a switch statement to save the information depending on the number the user selected
            switch(bytChoiceTellWolf)
            {
                case 1: 
                {
                    //set the bolToldWolf to true since user told
                    player.setbolToldWolf(true);

                    //output message from wolf
                    JOptionPane.showMessageDialog(null, "WOLF: 'Ohh, that's an interesting place to live... especially on her own...'");

                    //call the method for wolf asking for cookies
                    giveWolfCookies(player, myGUIs);

                    //set boolean to true to loop again
                    bolChoicesAgain = false;
                }break;

                case 2: 
                {
                    //output message to user
                    JOptionPane.showMessageDialog(null, "Phew, nice job. Never tell a stranger where your grandma lives! (Especially not a wolf) You earned 10 gold coins!");

                    //update the coins to add REWARD_COINS because user didn't tell
                    player.setshrCoins((short)(player.getshrCoins()+REWARD_COINS));

                    //add this amount to the instance variable bolAddedCoins so if user loses I would remove this amount
                    bytAddedCoins += REWARD_COINS;

                    myGUIs.updateLabels(player);
                    
                    //set the boolean variable of told wolf to false since they didn't tell
                    player.setbolToldWolf(false);

                    //call the helper private method to deal with the amount of cookies the user would give the wolf
                    giveWolfCookies(player, myGUIs);

                    //set boolean to true to loop the question again
                    bolChoicesAgain = false;
                }break;

                default:
                {
                    //tell the user to enter a number between 1-2
                   JOptionPane.showMessageDialog(null, "Please enter a number between 1-2");

                    //set boolean to true to loop again
                    bolChoicesAgain = true;
                }break;
            }
        }while(bolChoicesAgain);

    }

    /*
     * Description: This is a private void helper method to deal with the number of cookies a user wants to give to the wolf.
     * Taking in the player object to access info
     * 
     * @author (Yasmin Mahdi)
     * @version (January 12, 2024)
     */
    private void giveWolfCookies(Player player, GameGUIs myGUIs)
    {
        //declare a byte variable to take in the direction user wants to take from the options
        byte bytUserInput = -1;

        //declare a variable of type boolean to loop again if user chooses a option that doesn't exist
        boolean bolChoicesAgain = true;

        //output message to user
        JOptionPane.showMessageDialog(null, "'Anyways!', the wolf says, 'I was really wondering if I could have some of those cookies! They're making my mouth\nwater just"+
        " looking at them.'\n\nThis wolf just seems so kind, you must give him some cookies! You must! Have you not been taught how to treat guests!\nLook"+
        " at this kind wolf with his sharp pointy teeth is just ready to dig into some cookies! That's all! Click OK to see options of cookie number\n" + 
        "to give Mr. Wolf!");

        //runs this block while the input number isn't 1, 2, 3, 4 - error trapping
        do
        {
            //code a try and catch for error trapping
            try
            {
                //ask user to choose from options
                bytUserInput = Byte.parseByte(JOptionPane.showInputDialog("How many cookies from the 24 you have, would you like to give Mr. Wolf?" + 
                "\n1) One\n2) Five\n3) Ten\n4)ALL"));

            }
            //catches if the number entered is over 127
            catch(Exception e)
            {
                //prints out "Please enter a number between 1-4" if the number is over 127
                JOptionPane.showMessageDialog(null, "Please enter a whole number between 1-4");
            }

            //a switch statement to save the information depending on the number the user selected
            switch(bytUserInput)
            {
                case 1: 
                {
                    //take away one cookie from the player
                    player.setbytCookieCount((byte)(player.getbytCookieCount()-1));

                    //tell user cookies have been done given
                    JOptionPane.showMessageDialog(null, "The cookies have been given to the wolf. How kind of you! The wolf thanks you and leaves the hut."+
                    "\nYou have passed level 2!");

                    //upgrade their level so they can go to level 3
                    player.setbytLevel((byte)3);

                    myGUIs.updateLabels(player);
                    
                    //set boolean to true to loop again
                    bolChoicesAgain = false;
                }break;

                case 2: 
                {
                    //take away five cookies from the player
                    player.setbytCookieCount((byte)(player.getbytCookieCount()-5));

                    //tell user cookies have been done given
                    JOptionPane.showMessageDialog(null, "The cookies have been given to the wolf. How kind of you! The wolf thanks you and leaves the hut.\nYou have passed level 2!");

                    //upgrade their level so they can go to level 3
                    player.setbytLevel((byte)3);

                    myGUIs.updateLabels(player);
                    
                    //set boolean to true to loop the question again
                    bolChoicesAgain = false;
                }break;

                case 3:
                {    
                    //take away ten cookies from the player
                    player.setbytCookieCount((byte)(player.getbytCookieCount()-10));

                    //tell user cookies have been done given
                    JOptionPane.showMessageDialog(null, "The cookies have been given to the wolf. How kind of you! The wolf thanks you and leaves the hut.\nYou have passed level 2!");

                    //upgrade their level so they can go to level 3
                    player.setbytLevel((byte)3);

                    myGUIs.updateLabels(player);
                    
                    //set boolean to false to END LOOP
                    bolChoicesAgain = false;
                }break;

                case 4:
                {    
                    //take away five cookies from the player
                    player.setbytCookieCount((byte)0);

                    //tell them they lose and call method exitOrRetry()
                    JOptionPane.showMessageDialog(null, "Sorry, you gave away all your cookies and grandma needs 12+! Also, how can you decorate NO COOKIES?? You have failed level 2");

                    //take back the coins given to user - that is saved in the bytAddedCoins variable
                    player.setshrCoins((short)(player.getshrCoins()-bytAddedCoins));

                    //call exit or retry method to end the game and give them choice
                    exitOrRetry(player);

                    //set boolean to false to END LOOP
                    bolChoicesAgain = false;
                }break;

                default:
                {
                    //tell the user to enter a number between 1-4
                    JOptionPane.showMessageDialog(null, "Please enter a number between 1-4");

                    //set boolean to true to loop again
                    bolChoicesAgain = true;
                }break;
            }
        }while(bolChoicesAgain);
    }

    /*
     * Description: This is a private void helper method to deal with taking out cookies from the oven if user chooses.
     * Taking in the player object to access info
     * 
     * @author (Yasmin Mahdi)
     * @version (January 12, 2024)
     */
    private void takeCookiesOut(Player player, GameGUIs myGUIs)
    {
        //declare a variable of type byte to hold the choice of the user for taking cookies out of the oven
        byte bytOvenChoice = -1;

        //try catch for error trapping
        try
        {
            //output message to user prompting for clicking one to take cookies out of oven
            bytOvenChoice = Byte.parseByte(JOptionPane.showInputDialog("Click 1 to take them out of the oven! If you prefer to leave them, enter any other number"));

        }
        catch(Exception e)
        {
            //prints out "Please enter a number if the number is over 127
            JOptionPane.showMessageDialog(null, "Please enter a whole number of either 1 or any other whole number");
        }

        //code an if statement for if the user finally chooses one then take out cookies
        if(bytOvenChoice == 1)
        {
            //output message
            JOptionPane.showMessageDialog(null, "Congrats! Your cookies look AMAZING! And it smells delicious. For your awesome work, you get 10 gold coins!");

            //update the coins
            player.setshrCoins((short)(player.getshrCoins()+REWARD_COINS));

            //add this amount to the instance variable bolAddedCoins so if user loses I would remove this amount
            bytAddedCoins += REWARD_COINS;

            //set the cookie number to 24 - since they made the cookies!
            player.setbytCookieCount((byte)24);

            myGUIs.updateLabels(player);
            
            //call the wolf arrival so user can come now
            wolfArrival1(player, myGUIs);
        }
        else
        {
            //output sorry you lost, and call the retry or exit method
            JOptionPane.showMessageDialog(null, "Oh no, your cookies burnt! I am sorry, but you failed level 2.");

            //take back the coins given to user - that is saved in the bytAddedCoins variable
            player.setshrCoins((short)(player.getshrCoins()-bytAddedCoins));

            //call method exit or retry for the user to choose now that they lost
            exitOrRetry(player);
        }
    }

}
