/**
 * Description: This class will hold the players Ingredient List as well as their decorating options for the cookies in one place so it can be all accessed
 * here when the user wants it. 
 *
 * @author (Yasmin Mahdi)
 * @version (January 10, 2024)
 */

class IngredientList
{
    //declare private instance variables of type string to hold the cookie type, icing color, and sprinkle type, along with any extra items
    private String strCookieType, strIcingColor, strSprinkleType, strExtraItem;
    
    //declare a final instance private variable to hold the number of rows for the list - set to six if they chose a fruit (but if later needed to be changed then it can)
    final byte FRUIT_ROWS = 6;
    
    //declare a final instance private variable to hold the number of rows for the list - set to five when they choose
    //sugar cookies since they don't need fruit.
    final byte SUGAR_ROWS = 5;
    
    //declare a final instance private variable to hold the number of columns for the list - set to 2 columns one for the name of
    //item and another for the status
    final byte LIST_COLUMNS = 2;
    
    //declare a 2D array of type string to hold the recipe. There will be 2 columns one for the items themselves and the second for the 
    //status of the items (missing or gotten)
    String [][] recipe;
        
    /*
     * Description: This is the default constructor for the IngredientList class which will default all the instance variables to default values
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public IngredientList() 
    {
        //default the instance variables to default values
        this.strCookieType = "unknown";
        this.strIcingColor = "unknown";
        this.strSprinkleType = "unknown";
        this.strExtraItem = "(empty)";
        
        //the 2D array will be created when the file is read back to the player object, and ingredientList object
        //this is to ensure that the array has the appropriate number of rows based on the users choice of cookie
    }
    
     /*
     * Description: This is the overloaded constructor for the IngredientList class which will take the information in from the user and 
     * populate the instance variables with it
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public IngredientList(String cookieType, String icingColor, String sprinkleType) 
    {
        //set the instance variables to info coming in
        this.strCookieType = cookieType;
        this.strIcingColor = icingColor;
        this.strSprinkleType = sprinkleType;
        
        //set the extra items variable to a default because this wont be used unless the user chooses an item like
        //fruit for example, when they don't need it for a sugar cookie
        this.strExtraItem = "(empty)";
        
        //code an if statement for if the user chose a sugar cookie
        if(strCookieType.equalsIgnoreCase("Sugar Cookies"))
        {
            //set the recipe to be the SUGAR_ROWS final variable and 2 columns
            recipe = new String[SUGAR_ROWS][LIST_COLUMNS];
            
            //add the Ingredients that ALL cookies need 
            recipe[0][0] = "Eggs";
            recipe[1][0] = "Sugar";
            recipe[2][0] = "Flour";
            recipe[3][0] = "Butter";
            recipe[4][0] = "Milk";
        }
        else
        {
            //set the recipe to be the FRUIT_ROWS final variable and 2 columns
            recipe = new String[FRUIT_ROWS][LIST_COLUMNS];
            
            //add the Ingredients that ALL cookies need - including the chosen fruit of the user
            recipe[0][0] = "Eggs";
            recipe[1][0] = "Sugar";
            recipe[2][0] = "Flour";
            recipe[3][0] = "Butter";
            recipe[4][0] = "Milk";
            
            //code an if statement for if the user chose raspberry cookies to add raspberries to their list
            //and blueberries for blueberry cookies
            if(strCookieType.equalsIgnoreCase("Raspberry Cookies"))
            {
                recipe[5][0] = "Raspberries";
            }
            else
            {
                recipe[5][0] = "Blueberries";
            }
            
        }
        
        //code two embedded loops to save missing to the second column of the 2D array. 
        //First loop is through the rows and the second is through the columns
        for (byte i= 0;i<recipe.length;i++)
        {
            for(byte j = 1;j<recipe[0].length;j++)
            {
                //set the array column to missing
                recipe[i][j] = "(missing)"; 
                
            }
        }        
        
    }
    
    /*
     * Description: This is a method to allow for the private strCookieType variable to be accessed for viewing outside of this class. It's a 
     * nonvoid that will return the variable when called
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public String getstrCookieType()
    {
        return this.strCookieType;
    }
    
    /*
     * Description: This is a method to allow for the private SUGAR_ROWS variable to be accessed for viewing outside of this class. It's a 
     * nonvoid that will return the variable when called
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public byte getSUGAR_ROWS()
    {
        return this.SUGAR_ROWS;
    }
    
    /*
     * Description: This is a method to allow for the private LIST_COLUMNS variable to be accessed for viewing outside of this class. It's a 
     * nonvoid that will return the variable when called
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public byte getLIST_COLUMNS()
    {
        return this.LIST_COLUMNS;
    }
    
    /*
     * Description: This is a method to allow for the private FRUIT_ROWS variable to be accessed for viewing outside of this class. It's a 
     * nonvoid that will return the variable when called
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public byte getFRUIT_ROWS()
    {
        return this.FRUIT_ROWS;
    }
    
    /*
     * Description: This is a method to allow for the private strSprinkleType variable to be accessed for viewing outside of this class. It's a 
     * nonvoid that will return the variable when called
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public String getstrSprinkleType()
    {
        return this.strSprinkleType;
    }
    
    /*
     * Description: This is a method to allow for the private strIcingColor variable to be accessed for viewing outside of this class. It's a 
     * nonvoid that will return the variable when called
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public String getstrIcingColor()
    {
        return this.strIcingColor;
    }
    
    /*
     * Description: This is a method to allow for the private strExtraItem variable to be set outside of this class. It's a void which will
     * take in the changes required as a parametre
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public void setstrExtraItem(String c)
    {
        //set the input to the variable
        this.strExtraItem = c;
    }
    
    /*
     * Description: This is a method to allow for the private strIcingColor variable to be set outside of this class. It's a void which will
     * take in the changes required as a parametre
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public void setstrIcingColor(String c)
    {
        //set the input to the variable
        this.strIcingColor = c;
    }
    
    /*
     * Description: This is a method to allow for the private strSprinkleType variable to be set outside of this class. It's a void which will
     * take in the changes required as a parametre
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public void setstrSprinkleType(String c)
    {
        //set the input to the variable
        this.strSprinkleType = c;
    }
    
    /*
     * Description: This is a method to allow for the private strCookieType variable to be set outside of this class. It's a void which will
     * take in the changes required as a parametre
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public void setstrCookieType(String c)
    {
        //set the input to the variable
        this.strCookieType = c;
    }
    
    /*
     * Description: This is a void private helper method that will return the list of ingredients when called in the toString of the 
     * class
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    private String outputList()
    {
        //declare a variable of type string to hold the list to be returned
        String strOutput = "";
        
        //code two embedded loops to output the 2D Array. First loop is through the rows and the second is through the columns
        for (byte i= 0;i<recipe.length;i++)
        {
            for(byte j = 0;j<recipe[0].length;j++)
            {
                //populate the string variable to the value in this 2D array
                strOutput += recipe[i][j] + "\t\t";    
                
            }
            
            //new line for every new row
            strOutput += "\n";
        }
        
        //return the string variable
        return strOutput;
    }
    
    /*
     * Description: This is a public method that will return the decorating options of the user when called - public because called
     * in other classes
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public String decoratingChoices()
    {
        return "Cookie Type:" + this.strCookieType + "\nIcing Color: " + this.strIcingColor +
        "\nSprinkle Type: " + this.strSprinkleType + "\nExtra Item: " + this.strExtraItem;
    }
    
    /*
     * Description: This is a toString for this class which will output everything from the ingredient list to the decorating options user chose
     *
     * @author (Yasmin Mahdi)
     * @version (January 10, 2024)
     *
     */
    public String toString()
    {
        return "COOKIE INGREDIENT LIST:\n" + outputList() + "\nDECORATING:\n" + decoratingChoices();
    }
}

