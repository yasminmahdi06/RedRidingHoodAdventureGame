/**
 * Description: This will be the player class which will hold all the attributes and info of the player like their Ingredient List for the cookies
 * and their name, as well as their coins, cookie count and their level. This object will be read and written to a file to keep the users information
 *
 * @author (Yasmin Mahdi)
 * @version (January 9, 2024)
 */

//import the JOptionPane from java library for user input
import javax.swing.JOptionPane;

class Player
{
    //declare an instance variable of type IngredientList to hold the list for the player
    IngredientList list;
    
    //declare an instance private variable of type boolean to hold whether the user told the wolf where
    //grandma lives or not. This will be important to be saved for when the user gets to level 3 and 
    //reach grandma's house
    private boolean bolToldWolf = false;
    
    //declare an instance private variable of type string to hold the users name
    private String strName;
    
    //declare an instance private variable of type short to hold the coins they get as they play the game - the max amount will be 200 coins!******
    private short shrCoins;
    
    //declare a variable of type byte to hold the number of cookies which will not exceed 24 - will be set to 24
    //after they bake the cookies in level 2
    private byte bytCookieCount;
    
    //declare a variable of type byte to hold the level user is on - start it at level 1
    private byte bytLevel = 1;

    /*
     * Description: This is the default constructor for the player class which will default all the instance variables to default values
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public Player() 
    {
        //default the instance variables to default values
        this.strName = "unknown";
        this.shrCoins = 0;
        this.bytCookieCount = 0;
        list = new IngredientList();
    }
    
    /*
     * Description: This is a method to allow for the private bytLevel variable to be set outside of this class. It's a void which will
     * take in the changes required as a parametre
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public void setbytLevel(byte l)
    {
        //set the input to the variable
        this.bytLevel = l;
    }
    
    /*
     * Description: This is a method to allow for the private strName variable to be set outside of this class. It's a void which will
     * take in the changes required as a parametre
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public void setstrName(String c)
    {
        //set the input to the variable
        this.strName = c;
    }
    
    /*
     * Description: This is a method to allow for the private bytCookieCount variable to be set outside of this class. It's a void which will
     * take in the changes required as a parametre
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public void setbytCookieCount(byte c)
    {
        //set the input to the variable
        this.bytCookieCount = c;
    }
    
    /*
     * Description: This is a method to allow for the private shrCoins variable to be set outside of this class. It's a void which will
     * take in the changes required as a parametre
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public void setshrCoins(short c)
    {
        //set the input to the variable
        this.shrCoins = c;
    }
    
    /*
     * Description: This is a method to allow for the private bolToldWolf variable to be set outside of this class. It's a void which will
     * take in the changes required as a parametre
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public void setbolToldWolf(boolean c)
    {
        //set the input to the variable
        this.bolToldWolf = c;
    }
    
    /*
     * Description: This is a method to allow for the private bolToldWolf variable to be accessed for viewing outside of this class. It's a 
     * nonvoid that will return the variable when called
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public boolean getbolToldWolf()
    {
        return this.bolToldWolf;
    }
    
    /*
     * Description: This is a method to allow for the private shrCoins variable to be accessed for viewing outside of this class. It's a 
     * nonvoid that will return the variable when called
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public short getshrCoins()
    {
        return this.shrCoins;
    }
    
    /*
     * Description: This is a method to allow for the private strName variable to be accessed for viewing outside of this class. It's a 
     * nonvoid that will return the variable when called
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public String getstrName()
    {
        return this.strName;
    }
    
    /*
     * Description: This is a method to allow for the private bytCookieCount variable to be accessed for viewing outside of this class. It's a 
     * nonvoid that will return the variable when called
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public byte getbytCookieCount()
    {
        return this.bytCookieCount;
    }
    
    /*
     * Description: This is a method to allow for the private bytLevel variable to be accessed for viewing outside of this class. It's a 
     * nonvoid that will return the variable when called
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public short getbytLevel()
    {
        return this.bytLevel;
    }
    
    /*
     * Description: This is a method to output get the personal information of the user when called - its public to allow 
     * outside access to it
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public void getPersonalInfo()
    {
        //output a welcome message
        JOptionPane.showMessageDialog(null, "Ah Red Riding Hood, a classical game of a young girl headed to her grandma's house to give her some " +
        "cookies to feel better.\nBut who knew ol' grandma was quite picky with the cookies she likes. Today you must collect " +
        "the ingredients, bake the cookies,\nand decorate at least 12 to offer to grandma. Oh and watch out for creatures " +
        "lurking around...");
        
        //ask the user for their name to have the program be more user friendly
        this.strName = JOptionPane.showInputDialog("Wait, I never got your name player? What is it? \n(if you want to"+ 
        " stay anonymous please click OK)");        
        
        //code an if statement for if the user doesnt enter a name to automatically set it to be Little Red
        if(this.strName.equals(""))
        {
            //set the strUserName to Little Red
            this.strName = "Little Red";
        }
    }
    
    /*
     * Description: This is a void method that will ask for the users cookie options like the type, icing color and sprinkle type
     * and send it to the IngredientList class. This will be public as it's used in the main class
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public void cookieOption()
    {
        //declare a variable of type string to hold the cookie type, icing color, and sprinkle type
        String strCookieType = "", strIcingColor = "", strSprinkleType = "";
        
        //declare a byte variable to take in the type of cookie/icing color/sprinkle type user wants from the list and save accordingly
        byte bytUserInput = -1;

        //declare a variable of type boolean to loop again if user chooses a option that doesn't exist
        boolean bolChoicesAgain = true;
        
        JOptionPane.showMessageDialog(null, "Alright then " + this.strName + ", time for the adventure to begin! But don't think we can " +
        "start collecting right away! Oh no, just as \ngrandma always says... with every good cookie comes a good recipe! " +
        "Grandma loves a variety of different flavors. \nPlease click OK to choose your cookie flavor from the given option!");
        
        //runs this block while the input number isn't 1, 2, 3 - error trapping
        do
        {
            //code a try and catch for error trapping
            try
            {
                //ask user to choose from options
                bytUserInput = Byte.parseByte(JOptionPane.showInputDialog("1) Blueberry Cookies\n2) Raspberry Cookies \n3) Sugar Cookies"));

            }
            //catches if the number entered is over 127
            catch(Exception e)
            {
                //prints out "Please enter a number between 1-3" if the number is over 127
                JOptionPane.showMessageDialog(null, "Please enter a whole number between 1-3");
            }

            //a switch statement to save the information depending on the number the user selected
            switch(bytUserInput)
            {
                case 1: 
                {
                    //set the variable of cookies to the variable for it
                    strCookieType = "Blueberry Cookies";
                    
                    //set boolean to true to loop again
                    bolChoicesAgain = false;
                }break;
                
                case 2: 
                {
                    //set the variable of cookies to the variable for it
                    strCookieType = "Raspberry Cookies";
                    
                    //set boolean to false to end loop
                    bolChoicesAgain = false;
                }break;
                
                case 3:
                {    
                    //set the variable of cookies to the variable for it
                    strCookieType = "Sugar Cookies";
                    
                    //set boolean to false to END LOOP
                    bolChoicesAgain = false;
                }break;
                
                default:
                {
                    //tell the user to enter a number between 1-3
                    JOptionPane.showMessageDialog(null, "Please enter a number between 1-3");
    
                    //set boolean to true to loop again
                    bolChoicesAgain = true;
                }break;
            }
        }while(bolChoicesAgain);
        
        //ask user to choose from options
        JOptionPane.showMessageDialog(null, "Great choice! Oh wait but you know grandma also loves 'eating with her eyes'! The cookies must be"+
        " decorated!\nPlease click OK to choose the icing color you would like to decorate with from the given options!");
        
        //runs this block while the input number isn't 1, 2, 3 - error trapping
        do
        {
            try
            {
                //give user options
                bytUserInput = Byte.parseByte(JOptionPane.showInputDialog("1) Pink Icing\n2) White Icing \n3) Blue Icing"));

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
                    
                    //set boolean to true to loop again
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
        
        //ask user to choose option
        JOptionPane.showMessageDialog(null, "Good idea! Now time to sprinkle it up with some sprinkles!! Not funny? Anyways, please click OK to choose the"+
        " sprinkle type from the given options to decorate the cookies with!");
    
        //runs this block while the input number isn't 1, 2, 3 - error trapfgreatping
        do
        {
            try
            {
                //give user options
                bytUserInput = Byte.parseByte(JOptionPane.showInputDialog("1) Star Sprinkles\n2) Circle Sprinkles \n3) Heart Sprinkles"));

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
                    
                    //set boolean to false to END LOOP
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
        
        //create the IngredientList variable and send in all the information collected
        list = new IngredientList(strCookieType, strIcingColor, strSprinkleType);
        
        //tell user to click start to go to level 1
        JOptionPane.showMessageDialog(null, "Your all set, " + this.strName + "! Let the game begin...");
    }
    
    /*
     * Description: This is a private void helper method that will output the text slowly to the user for the stories
     * so they don't get overwhelmed with words all at once, since that would be boring
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     */
    private void printTextSlowly(String text, int delayMillis) 
    {
        //firstly, making a character array to hold each character of the string. Example (Hi becomes H, I)
        //Each character in the string becomes an element in the array. (toCharArray makes the characters in text separate)
        char[] characters = text.toCharArray();
        
        //for loop for as long as character array length is
        for (int i = 0; i < characters.length; i++) 
        { 
            //printing out the specific character at the array 
            System.out.print(characters[i]); 
            
            //code a try catch to delay the output of each characters in the string
            try 
            {
                // Introduce a delay between characters
                Thread.sleep(delayMillis);
                
            } 
            catch (InterruptedException e) 
            { 
                //make sure nothing happens while the thread is "sleeping"
                //output message for the exception
                JOptionPane.showMessageDialog(null, "Something went wrong when delaying the output of string.");
            }
        }
    }
    
    /*
     * Description: This is the toString to output the needed information for the user to look at, at all times as they
     * play in the game.
     *
     * @author (Yasmin Mahdi)
     * @version (January 9, 2024)
     *
     */
    public String toString()
    {
         return "Player Name: " + this.strName + "     Coins: " + this.shrCoins + "     Cookies: " + this.bytCookieCount;
    }
}