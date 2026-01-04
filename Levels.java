/**
 * Description: This will be the levels SUPERCLASS which will be inherited by the level1, level2, and level3 subclasses. It will have the very important
 * writeObject method which will allow for the classes to write the users information to a file when they exit the game so their progress and information
 * isn't lost when they come back.
 *
 * @author (Yasmin Mahdi)
 * @version (January 10, 2024)
 */

//import the io from java library to use file IO (file reading/writing)
import java.io.*;

//import the JOptionPane from java library for user input
import javax.swing.JOptionPane;

public class Levels
{
    //declare an instance variable of type boolean for all of the subclasses to have. This will be required when seeing the 
    //user wants to retry the level or not
    boolean bolRetry;
    
    //declare an instance variable of type byte to hold the added coins given to user so if they lose,
    //they are taken back from them - used in level 2 and 3 subclass so declared here
    byte bytAddedCoins;
    
    /*
     * Description: This is a void method that will deal with the users decision on exiting the game
     * (which it would write their info to the file), or retrying the level, which would call that recursive method
     * that deals with level launching. This is used in all of the subclasses of the Levels superclass,
     * so it will be created here
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     */
    public void exitOrRetry(Player player)
    {
        //declare a variable of type byte to hold the choice of user
        byte bytChoice = -1;

        //declare a variable of type boolean to run question again if user errors
        boolean bolChoicesAgain = true;

        //runs this block while the input number isn't 1, 2 - error trapping
        do
        {
            //code a try and catch for error trapping
            try
            {
                //prompt user with the options
                bytChoice = Byte.parseByte(JOptionPane.showInputDialog("1) Exit Game\n2) Retry Level"));

            }
            //catches if the number entered is over 127
            catch(Exception e)
            {
                //prints out "Please enter a number between 1-2" if the number is over 127
                JOptionPane.showMessageDialog(null, "Please enter a whole number between 1-2");
            }

            //a switch statement to save the information depending on the number the user selected
            switch(bytChoice)
            {
                case 1: 
                {
                    //set the bolRetry to false since they don't want to play again
                    bolRetry = false;

                    //set boolean to true to loop again
                    bolChoicesAgain = false;
                }break;

                case 2: 
                {
                    //set the bolRetry to true since they want to play again
                    bolRetry = true;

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
     * Description: This is a method to allow for the private bolRetry variable to be accessed for viewing outside of this class. It's a 
     * nonvoid that will return the variable when called
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public boolean getbolRetry()
    {
        return this.bolRetry;
    }
    
    /*
     * Description: This is a method to write the object player (which is coming in as a parametre) to the file to save user progress. It is also 
     * taking in the file name to which it will write the information to. This is using printwriter to save each of the instance
     * variables needed - since no methods need to be saved, object reading and writing is not needed
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public void writeObject(Player player, String strFileName)
    {
        //code a try catch to ensure that the code does not crash if an error arises in writing to the object
        try
        {
            //declare a variable of type PrintWriter and name it out, this will be used to write to file
            PrintWriter out;
            
            //initialize the printwriter variable and connect it to the filewriter which will write to the said
            //file
            out = new PrintWriter(new FileWriter(strFileName));
            
            //now send in all the needed instance variables of the user that is in the player object
            //to the file
            out.println(player.getstrName());
            
            out.println(player.getshrCoins());
            
            out.println(player.getbytLevel());
            
            out.println(player.getbytCookieCount());
            
            out.println(player.list.getstrCookieType());
            
            out.println(player.list.getstrIcingColor());
            
            out.println(player.list.getstrSprinkleType());
            
            //code two embedded loops to write the information from the 2D Array. 
            //First loop is through the rows and the second is through the columns - for column 2 hardcode them all to missing
            for (byte i= 0;i<player.list.recipe.length;i++)
            {
                for(byte j = 0;j<player.list.recipe[0].length;j++)
                {
                    //send out the 2D arrays info into the file
                    out.println(player.list.recipe[i][j]);
                    
                }
            }
            
            //close file once done writing
            out.close();
        }
        //this is the catch to catch the following two errors, one for  if the file is not found, and another if there is something wrong
        //with the file
        catch (FileNotFoundException e) 
        {
            JOptionPane.showMessageDialog(null, "Error: Cannot open file for writing");
        } 
        catch (IOException e) 
        {
            JOptionPane.showMessageDialog(null, "Error: Cannot write to file");
        }
    }
}