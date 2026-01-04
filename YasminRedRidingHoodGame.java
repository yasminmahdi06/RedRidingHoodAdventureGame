/**
 * Description: This class will be the main testing class which will launch the Red Riding Hood Adventure Game by first 
 * creating the player object (from the player class), create the guis by calling the class, then start the game by reading
 * a file to which any past user information would have been stored if they played before, and from there launch the levels 
 * to play by creating a level 1 object, then level 2, etc depending on their level.
 *
 * @author (Yasmin Mahdi)
 * @version (January 9, 2024)
 */

//import everything in swing to access JOptionpane
import javax.swing.JOptionPane;

//import java io for file io
import java.io.*;

public class YasminRedRidingHoodGame 
{
    public static void main(String[] args)
    {        
        //declare a final variable of type string to hold the file name and set it to playerAccount.txt
        final String strFileName = "playerAccount.txt";
        
        //declare a variable of type Player object and initialize it by calling the default constructor
        Player player = new Player();
        
        //call the gameGUI's class
        GameGUIs myGUIs = new GameGUIs(player); 
        
        //now start the game, and launch the level
        startOfGame(strFileName, player, myGUIs);
    }
    
    /*
     *
     * Description: This is a helper private void method that will take in the player object and file name and read the 
     * file and save the information read
     * 
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    private static void readObject(Player player, String strFileName)
    {        
        //code a try and catch for the file reading, to ensure that any errors are caught
        try 
        {
            //declare a variable of type BufferedReader to store incoming information, call it "in"
            BufferedReader in;
            
            //build the buffered reader - and inside create a new filereader which connects to the file itself and to the BR as well
            in = new BufferedReader(new FileReader(strFileName));
            
            //using the BR - in - to read in the lines from the file
            //BR brings in strings - so we have to parse to the data types
            player.setstrName(in.readLine());
            player.setshrCoins(Short.parseShort(in.readLine()));
            player.setbytLevel(Byte.parseByte(in.readLine()));
            player.setbytCookieCount(Byte.parseByte(in.readLine()));
            player.list.setstrCookieType(in.readLine());
            player.list.setstrIcingColor(in.readLine());
            player.list.setstrSprinkleType(in.readLine());
            
            //default the 2D array to have the number of rows based on their cookie choice
            if(player.list.getstrCookieType().equalsIgnoreCase("Sugar Cookies"))
            {
                //set the recipe to be the ROWS final variable and 2 columns
                player.list.recipe = new String[player.list.getSUGAR_ROWS()][player.list.getLIST_COLUMNS()];
            }
            else
            {
                //set the recipe to be the FRUIT_ROWS final variable and LIST_COLUMNS number of columns - these are final variables
                //in the ingredient list class
                player.list.recipe = new String[player.list.getFRUIT_ROWS()][player.list.getLIST_COLUMNS()];
                
            }
            
            //code two embedded loops to read in the information to the 2D Array. 
            //First loop is through the rows and the second is through the columns
            for (byte i= 0;i<player.list.recipe.length;i++)
            {
                for(byte j = 0;j<player.list.recipe[0].length;j++)
                {
                    //set the incoming information into the different indexes of the 2D array
                    player.list.recipe[i][j] = in.readLine();
                    
                }
            }
            
            //close the file now that reading is done
            in.close();
        } 
        //in file IO there are three exceptions that we use mainly 
        //this one is for when the computer is unable to open/find file to read it (meaning that file is not in folders)
        catch (FileNotFoundException e) 
        {
            JOptionPane.showMessageDialog(null, "Error: Cannot open file for reading");
        } 
        //file is corrupted - we hit the end of the file but the program isn't letting you see it
        catch (EOFException e) 
        {
            JOptionPane.showMessageDialog(null, "Error: EOF encountered, file may be corrupt");
        } 
        //error for when the computer can't read from file
        catch (IOException e) 
        {
            JOptionPane.showMessageDialog(null, "Error: Cannot read from file");
        }
    }
    
    /*
     * Description: This is a helper private void method that launches the game. It is in a method so if the user decides to play the game all over
     * again, after they have won, I can take them back to this, where they can get a choice to change their decorating options, etc, before going
     * back to level one and beginning.
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     */
    private static void startOfGame(String strFileName, Player player, GameGUIs myGUIs)
    {
        //declare a constant variable of type byte to hold the first level for checking against
        //users progressed levels
        //final byte FIRST_LEVEL = 1;
        
        //declare a variable of type boolean to allow for the message "u sure ur done" to be asked again if the user clicks cancel
        boolean bolAskAgain;
            
        //declare a variable of type int to hold the response of the user from a JOptionPane YES_NO message box
        int intResponse;
        
        //make a file and connect it to the file name so I can see if this file exists before calling the readObject() method, and
        //reading the file
        File file = new File(strFileName);
        
        //code an if statement for if the file exists then read it for information, if it doesn't call the methods inside of player object
        //to collect and save information on that player
        if(file.exists())
        {
            //call the private helper method readObject to read the file now that we know it exists
            readObject(player, strFileName);
            
            JOptionPane.showMessageDialog(null, "Welcome back, " + player.getstrName() + "! Let's continue to the level"+
            " where you left off!");
            
            myGUIs.updateLabels(player);
            
            //if the user is on level 1 then they can change the cookie options but otherwise they must stick to their choice
            //code an if statement for this
            if(player.getbytLevel() == 1)
            {                
                //code a do while loop to ask this question again if the user decides to click the cancel button on the confirm dialog message
                do
                {
                    //output message to user making sure that the user is ready to submit their cards, also remind them of what their total is in this
                    //use a confirm dialog so user can answer yes or no
                    intResponse = JOptionPane.showConfirmDialog(null, "Welcome back, " + player.getstrName() + "!\nWould you like to change your cookie "+
                    "options from last time?\n\nAs a reminder they were:\n" + player.list.decoratingChoices() + "\n");
                        
                    //code an if statement to output certain things depending on the users response
                    //first have an if for when the user has clicked "yes" - this will tell them if they won/lost/drew and update score
                    //then call the end round method
                    if(intResponse == JOptionPane.YES_OPTION)
                    {
                        //call the cookieOption()
                        player.cookieOption();
                          
                        //set bolAskAgain to false (user chose an option no need to ask question again)
                        bolAskAgain = false;
                    }
                    //code an else if for when the user says no they are not done.
                    //this will close the message and allow the user to continue as normal without removing any of their progress
                    else if (intResponse == JOptionPane.NO_OPTION)
                    {
                        //set the boolean to false (user chose an option no need to ask again)
                        bolAskAgain = false;               
                        
                    }
                    //code an else for when the user chooses cancel or clicks X on the message to tell them they need to answer the
                    //prompt
                    else
                    {
                        //output a message telling them to please select an option
                        JOptionPane.showMessageDialog(null, "Please select yes or no to answer the prompt.");
                            
                        //set the boolean bolAskAgain to true so the user can be asked again (they have to pick one)
                        bolAskAgain = true;
                    }
                }while(bolAskAgain);
            }
        }
        //if the file doesn't exist then ask for their info
        else
        {
            //call the method getPersonalInfo() that is in the player class to ask for their name
            player.getPersonalInfo();
            
            myGUIs.updateLabels(player);
            
            //call the method cookieOption() from the player class which will ask for their cookie choices for grandma
            player.cookieOption();
        }
        
        //launch the level for user
        launchLevel(player, strFileName, myGUIs);
    }
    
    /*
     * Description: This is a helper private void method that takes in the player object and the file name to launch each level (by creating an object of the
     * class depending on the user's level). It is coded to be a recursion, meaning it will go from level to level until it hits level 3, then give the user
     * the choice to play the whole game again (starting from level 1), or exit the game.
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     */
    private static void launchLevel(Player player, String strFileName, GameGUIs myGUIs)
    {
        //declare a variable of type string to hold the users response to questions
        String strUserResponse;
        
        JOptionPane.showMessageDialog(null, "In launch");
        
        //code an if statement for if the player's level is 3 (base case), then let them play it. In there, they will be asked if they want to 
        //play the game again or not.
        if(player.getbytLevel() == 3)
        {
            //declare a variable of type level3 and initialize it by calling its default constructor - this will be where the game will start
            Level3 lvlThree = new Level3(player, myGUIs);
            
            //code an if statement for if the player's level is set to 1 inside of the objects functionality, then
            //that means user wants to play game again, so call the method playGameAgain, which will ask them if they
            //want to play.
            if(player.getbytLevel() == 1)
            {
                //call the helper private method to ask them if they want to play again and congratulate them for winning
                playGameAgain(player, strFileName, lvlThree, myGUIs);
            }
            //otherwise, if the bolRetry variable is true, it means they want to try the level again so call the recursive method
            else if(lvlThree.getbolRetry())
            {
                //call the launch level method to play the game and send in the player object and file name as a parametre
                launchLevel(player, strFileName, myGUIs);
            }
            //otherwise it means that the bolRetry() is false and they want to leave the game so save their progress
            else 
            {
                //output thanks for playing
                JOptionPane.showMessageDialog(null, "Thank you so much for playing! Come again!");
                
                //call the resetinfo method
                resetInfo(player, myGUIs);
                
                //call the method writeObject() to save all their information such as coins
                lvlThree.writeObject(player, strFileName);
                
                System.exit(0);
            }
        }
        //if the user's level is currently one then let them play the level. There will be a bolRetry variable that will be accessed to check if they
        //want to retry the level or continue playing
        else if(player.getbytLevel() == 1)
        {
            //create a level one object for them to start playing
            Level1 lvlOne = new Level1(player, myGUIs);
            
            //code an if statement for if the level has been incremented to the next one (won), or the bolRetry variable is true (lost and want to retry)
            //then call the recursive method to go to next level or play the level again
            //otherwise, the user wants to exit (after either winning or losing) so call the objectWriter to save info
            if(player.getbytLevel() == 2 || lvlOne.getbolRetry())
            {
                //call the launch level method to play the game again or let them retry level
                //send in the player object and file name as a parametre
                launchLevel(player, strFileName, myGUIs);
            }
            else 
            {
                //output thanks for playing
                JOptionPane.showMessageDialog(null, "Thank you so much for playing! Come again!");
                
                //call the resetinfo method
                resetInfo(player, myGUIs);
                
                //call the method writeObject() to save all their information such as coins
                lvlOne.writeObject(player, strFileName);
                
                //exit
                System.exit(0);
            }
        }
        else
        {
            //create a level two object for them to start playing
            Level2 lvlTwo = new Level2(player, myGUIs);
            
            JOptionPane.showMessageDialog(null, "out of level 2");
            
            //code an if statement for if the level has been incremented to the next one (won), or the bolRetry variable is true (lost and want to retry)
            //then call the recursive method to go to next level or play the level again
            //otherwise, the user wants to exit (after either winning or losing) so call the objectWriter to save info
            if(player.getbytLevel() == 3 || lvlTwo.getbolRetry())
            {
                //call the launch level method to play the game again or let them retry level
                //send in the player object and file name as a parametre
                launchLevel(player, strFileName, myGUIs);
            }
            else
            {
                //output thanks for playing
                JOptionPane.showMessageDialog(null, "Thank you so much for playing! Come again!");
                
                //call the resetinfo method
                resetInfo(player, myGUIs);
                
                //call the method writeObject() to save all their information such as coins
                lvlTwo.writeObject(player, strFileName);
                
                System.exit(0);
            }
        }
    }    
    
    /*
     * Description: This is a private void method that will allow for the players information to be reset back to missing for the 
     * list they have, and also the number coins to go back to 0 since they failed the level. Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     */
    private static void resetInfo(Player player, GameGUIs myGUIs)
    {
        //code two embedded loops to save missing to the second column of the 2D array. First loop is through the rows and the second is through the columns
        for (byte i= 0;i<player.list.recipe.length;i++)
        {
            for(byte j = 1;j<player.list.recipe[0].length;j++)
            {
                //set the array column to missing for when they play the level again
                player.list.recipe[i][j] = "(missing)";  
                
            }
        }    
        
        //set coin back to zero
        player.setshrCoins((byte)0);
        
        //update label
        myGUIs.updateLabels(player);
    }
    
    /*
     * Description: This is a helper private void method that, when the user is done the entire game, and their level is set back to 1
     * (as an indication that they are done everything for the if statement), they will be asked if they want to play the game again
     * if they say yes, then the method launchLevel will be called to allow them to play level1 and continue from there. Otherwise
     * their info will be set back to 0 coins and 0 cookies and their file - like name will be saved for them to play next time
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     */
    private static void playGameAgain(Player player, String strFileName, Levels lvlThree, GameGUIs myGUIs)
    {
        //declare a variable of type boolean to allow for the message "u sure ur done" to be asked again if the user clicks cancel
        boolean bolAskAgain;
            
        //declare a variable of type int to hold the response of the user from a JOptionPane YES_NO message box
        int intResponse;
        
        //code a do while loop to ask this question again if the user decides to click the cancel button on the confirm dialog message
        do
        {
            //output message to user making sure that the user is ready to play game again, also remind them of what their total is in this
            //use a confirm dialog so user can answer yes or no
            intResponse = JOptionPane.showConfirmDialog(null, "CONGRATULATIONS! You won the game!! Would you like to play again?\n" + 
            "(Note that your coins and cookies will be reset back to 0)");
                
            //code an if statement to output certain things depending on the users response
            //first have an if for when the user has clicked "yes" - this will tell them if they won/lost/drew and update score
            //then call the end round method
            if(intResponse == JOptionPane.YES_OPTION)
            {
                //call the private void method resetinfo() to reset the player information
                resetInfo(player, myGUIs);
                
                //write their information to the file
                lvlThree.writeObject(player, strFileName);
                
                //call the launch level and start them off from level 1 again - if they want intro again, they
                //can click the instruction button
                launchLevel(player, strFileName, myGUIs);
                  
                myGUIs.updateLabels(player);
                
                //set bolAskAgain to false (user chose an option no need to ask question again)
                bolAskAgain = false;
            }
            //code an else if for when the user says no they are not done.
            //this will close the message and allow the user to continue as normal without removing any of their progress
            else if (intResponse == JOptionPane.NO_OPTION)
            {
                //output thanks for playing
                JOptionPane.showMessageDialog(null, "Thank you so much for playing! Come again!");
                
                //call the private void method resetinfo() to reset the player information
                resetInfo(player, myGUIs);
                
                //call the method writeObject() to save all their information such as coins
                lvlThree.writeObject(player, strFileName);
                
                //set the boolean to false (user chose an option no need to ask again)
                bolAskAgain = false;               
              
            }
            //code an else for when the user chooses cancel or clicks X on the message to tell them they need to answer the
            //prompt
            else
            {
                //output a message telling them to please select an option
                JOptionPane.showMessageDialog(null, "Please select yes or no to answer the prompt.");
                    
                //set the boolean bolAskAgain to true so the user can be asked again (they have to pick one)
                bolAskAgain = true;
            }
        }while(bolAskAgain);
        
        System.exit(0);
    }
    
    
}