/**
 * Description: This is a subclass, which inherits from the Levels superclass. It will have everything that is needed for level 1 of the game
 * to function as needed. It will have a method for each of the ingredients that the user needs to collect for the cookies, and there they will
 * either take it or not. There will be a boolean variable for each of the ingredients to ensure that the user has gotten through all of the
 * items before checking their list using a helper private method and moving them onto the next level if they have collected everything.
 *
 * @author (Yasmin Mahdi)
 * @version (Jan 11, 2024)
 */

//import the JOptionPane from java library for user input
import javax.swing.JOptionPane;

public class Level1 extends Levels
{
    //declare instance private variables of type boolean for each of the ingredients so once they run, this boolean turns to true, that way I know what next 
    //path the user should take next depending on what they have already finished
    private boolean bolEggs = false, bolFruit = false, bolFlour = false, bolMilk = false, bolButter = false, bolSugar = false;
    
    //declare instance private variable of type byte to hold the amount of coins they get for finding an item
    private final byte FOUND_AWARD = 5;
    
    //declare instance private variable of type byte to hold the amount of coins needed to purchase an item, 
    //whether that is the flour, or to make up for a missing item.
    private final byte ITEM_COST = 10;
    
    /*
     * Description: This is the default constructor for the Level1 class which will take in the player object
     * to access the required info from it. (this object will be sent around methods for use). Here the Player
     * will get an intro on the level and what they are supposed to do, then they will begin their journey from their
     * house to grandma by constantly choosing directions to travel until they hit all the required items
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     *
     */
    public Level1(Player player, GameGUIs myGUIs)
    {
        //declare a byte variable to take in the direction user wants to take from the options
        byte bytUserInput = -1;

        //declare a variable of type boolean to loop again if user chooses a option that doesn't exist
        boolean bolChoicesAgain = true;
        
        //output the player information (name, coins and cookie number), and their list which will have their cookie type, 
        //cookie decoration choices, and their list of ingredients they found/purchased in their previous level
        JOptionPane.showMessageDialog(null, "Here is your list for your convinence: \n\n" + player.list);
        
        //output to the user instructions
        JOptionPane.showMessageDialog(null, "LEVEL 1:\nWow you're already starting level 1! Well this level requires a bit of hard labour! We're going to"+
        " leave our cozy warm\ncottage to go out into the deep dark forest to collect essential baking ingredients for grandma's cookies! Check your\n"+
        "ingredients  list to make sure you are collecting everything. Oh no no don't be scared, I will be right there with you\nin the forest to guide"+
        " you! But you're going to have to pick the paths you want to enter! No way am I putting\nmyself out there first! But for every ingredient you "+
        "collect you will be rewarded with 5 coins! Let's get started!!\n");
        
        //runs this block while the input number isn't 1, 2, 3, 4 - error trapping
        do
        {
            //code a try and catch for error trapping
            try
            {
                //ask user to choose from options
                bytUserInput = Byte.parseByte(JOptionPane.showInputDialog("\nIn what direction do you want to begin your scavenge for ingredients for"+
                " grandma's cookies?\n1)Forward\n2)Backward\n3)Right\n4)Left"));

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
                    //call the method called sugar() which will give them them an option to pick it up or to leave it
                    sugar(player, myGUIs);
                    
                    //set boolean to false to END LOOP
                    bolChoicesAgain = false;
                }break;
                
                case 2: 
                {
                    //tell user that they can't do this
                    JOptionPane.showMessageDialog(null, "\nOh no! You don't want to go back into your house, you're just getting started! Please choose a"+
                    " different direction");
                    
                    //set boolean to true to loop the question again
                    bolChoicesAgain = true;
                }break;
                
                case 3:
                {    
                    //call the method called eggs() which will give them them an option to pick it up or to leave it
                    eggs(player, myGUIs);
                    
                    //set boolean to false to END LOOP
                    bolChoicesAgain = false;
                }break;
                
                case 4:
                {    
                    //call the method called fruits() which will give them them an option to pick it up or to leave it
                    fruits(player, myGUIs);
                    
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
     * Description: This is a private void method which will be the user going to get their fruits. here the user will get
     * the nice entertaining story of their journey, and then a choice whether they want to take this item or not.
     * After that, depending on where the user has already been in terms of item locations, they will be sent to the next item
     * required to collect all the items on the list. Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     */
    private void fruits(Player player, GameGUIs myGUIs)
    {
        //set the boolean to true since they have now gotten to the fruit path
        bolFruit = true;
        
        //declare variable of type string to hold the users choice of fruit
        String strChosenFruit = "";
        
        //declare a variable of type boolean to loop again if user chooses a option that doesn't exist
        boolean bolChoicesAgain = true;
        
        //declare a variable of type byte to hold the users choice of fruit
        byte bytUserInput = -1;
        
        JOptionPane.showMessageDialog(null, "You march along confidently and suddenly stop right into your tracks as something grabs your foot..."+
        "AHHHHH, you shout.\nBut don't be silly, it's just a bush! What other critters are around this early anyways! Silly you, the bush has\nwonderfully"+
        " ripe blueberries and raspberries! Click OK, to see the options to choose from!");

        //runs this block while the input number isn't 1, 2, 3 - error trapping
        do
        {
            //code a try and catch for error trapping
            try
            {
                //output to user instructions and question
                bytUserInput = Byte.parseByte(JOptionPane.showInputDialog("Would you like to take:\n1)Blueberries\n2)Raspberries\n3)none"));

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
                    //set the strChosenFruit to be added later
                    strChosenFruit = "Blueberries";
                    
                    //set boolean to false to END LOOP
                    bolChoicesAgain = false;
                }break;
                
                case 2: 
                {
                    //set the strChosenFruit to be added later
                    strChosenFruit = "Raspberries";
                    
                    //set boolean to false to END LOOP
                    bolChoicesAgain = false;
                }break;
                
                case 3:
                {    
                    //set the strChosenFruit to be added later
                    strChosenFruit = "";
                    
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
        
        //code an if statement for if the length of the 2D array to which the ingredients are on, is 6 in row length, then
        //it means that the user has chosen a fruit so I should compare the fruits that the user got from the choices
        //to the ones they need to either grant 5 coins or not
        if(player.list.recipe.length == player.list.FRUIT_ROWS)
        {
            //code another if statement of if the user chose the proper fruit give them 5 coins and if not, save that extra fruit they don't need to 
            //the extraitems variable
            if(player.list.recipe[5][0].equalsIgnoreCase(strChosenFruit))
            {
                //output message to user
                JOptionPane.showMessageDialog(null, "\nAmazing, that's most certainly an ingredient for grandma's cookies! Let's just hope they're not"+
                " poisonous!!\nHaha, I'm just kidding, I've been eating them for a while! ๑ᵔ⤙ᵔ๑ You've received 5 coins (your list has now been updated)\n");
                
                //update the coins to add 5
                player.setshrCoins((short)(player.getshrCoins()+ FOUND_AWARD));
                
                //update the list to say that fruit has been found
                player.list.recipe[5][1] = "FOUND";
                
                //update label
                myGUIs.updateLabels(player);
            }
            else
            {
                //add it as an extra item
                player.list.setstrExtraItem(strChosenFruit);
            }
        }
        //otherwise if the length of the 2D array is not 6 - meaning its 5 and they picked sugar cookies with no fruit needed, then
        //ensure that user has chosen none for the options to grant 5 coins
        else
        {
            //if they have NOT chosen none (as they should) and instead took a fruit (which is not needed) add it to the extra items and don't give
            //5 coins
            if(!strChosenFruit.equalsIgnoreCase(""))
            {
                //add it as an extra item
                player.list.setstrExtraItem(strChosenFruit);
            }
            else
            {
                //output message to user
                JOptionPane.showMessageDialog(null, "\nAlthough the fruit was tempting it's not required for sugar cookies! You definitely deserve the 5"+
                " coins because these\nare delicious!! ๑ᵔ⤙ᵔ๑");
                
                //update the coins to give them 5
                player.setshrCoins((short)(player.getshrCoins()+ FOUND_AWARD));
            }            
            
        }
    
        //output the player list and their info for them to see it
        JOptionPane.showMessageDialog(null, "Here is your list for your convinence: \n\n" + player.list);
        
        //code an if statement so depending on the places the user has visited for items, the next one would be decided
        if(bolSugar && bolEggs)
        {
            //call the next method
            lastTwoDestinations(player, myGUIs);
        }
        else if(bolEggs)
        {
            //call the next method
            sugar(player, myGUIs);
        }
        else if(bolSugar)
        {
            //call the next method
            eggs(player, myGUIs);
        }
        else
        {
            //runs this block while the input number isn't 1, 2, 3, 4 - error trapping
            do
            {
                //code a try and catch for error trapping
                try
                {
                    //ask user to choose from options
                    bytUserInput = Byte.parseByte(JOptionPane.showInputDialog("Where should we go next? \n1)Forward \n2)Backward\n3)Right\n4)Left"));
    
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
                        JOptionPane.showMessageDialog(null, "Oh no! It's a dead end! Please choose a different direction");
                        
                        //set boolean to true to loop the question again
                        bolChoicesAgain = true;
                        
                    }break;
                    
                    case 2: 
                    {
                        //tell user that they can't do this
                        JOptionPane.showMessageDialog(null, "Oh no! You don't want to go backward, we must keep going! Please choose a different direction");
                        
                        //set boolean to true to loop the question again
                        bolChoicesAgain = true;
                    }break;
                    
                    case 3:
                    {    
                        //call the method called sugar() which will give them them an option to pick it up or to leave it
                        sugar(player, myGUIs);
                        
                        //set boolean to false to END LOOP
                        bolChoicesAgain = false;
                    }break;
                    
                    case 4:
                    {    
                        //call the method called eggs() which will give them them an option to pick it up or to leave it
                        eggs(player, myGUIs);
                        
                        //set boolean to true to loop again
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
        
    }
    
    /*
     * Description: This is a private void method which will be the user going to get their eggs. here the user will get
     * the nice entertaining story of their journey, and then a choice whether they want to take this item or not.
     * After that, depending on where the user has already been in terms of item locations, they will be sent to the next item
     * required to collect all the items on the list. Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     */
    private void eggs(Player player, GameGUIs myGUIs)
    {
        //set the boolean to true since they have now gotten to the fruit path
        bolEggs = true;
        
        //declare a variable of type boolean to allow for the message "u sure ur done" to be asked again if the user clicks cancel
        boolean bolAskAgain;
            
        //declare a variable of type int to hold the response of the user from a JOptionPane YES_NO message box
        int intResponse;
        
        //code a do while loop to ask this question again if the user decides to click the cancel button on the confirm dialog message
        do
        {
            //output to user instructions and question
            //use a confirm dialog so user can answer yes or no
            intResponse = JOptionPane.showConfirmDialog(null, "As you're walking along you hear a sound...Shhhhhh stop walking I'm trying to listen!"+
            " CLUCK CLUCK! CLUCK CLUCK!\nOH MY IT'S A CHICKEN! Why I love chickens!! 🐔 Oh no.. I know that look...what do you need from the chicken...\nYou want"+
            " its eggs?? 🥚🥚🥚 Well that's quite rude but I suppose if we need them... Would you like to pick up the eggs\nfrom the chicken?\n");
                
            //code an if statement to output certain things depending on the users response
            //first have an if for when the user has clicked "yes" - this will tell them if they won/lost/drew and update score
            //then call the end round method
            if(intResponse == JOptionPane.YES_OPTION)
            {
                JOptionPane.showMessageDialog(null, "Even though the chicken didn't keep her eggs, you got another ingredient for grandma's cookies!"+
                "\nAmazing job! Here's 5 coins and a napkin to cry over the chicken's poor eggs!! (your list has now been updated)");
            
                //update the coins to give them 5 more
                player.setshrCoins((short)(player.getshrCoins()+ FOUND_AWARD));
                
                //update the list to say that eggs has been found
                player.list.recipe[0][1] = "FOUND";
                  
                //update label
                myGUIs.updateLabels(player);
                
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
        
        //output needed info for user to see
        JOptionPane.showMessageDialog(null, "Here is your list for your convinence: \n\n" + player.list);
        
        //code an if statement so depending on the places the user has visited for items, the next one would be decided
        if(bolSugar && bolFruit)
        {
            lastTwoDestinations(player, myGUIs);
        }
        else if(bolSugar)
        {
            fruits(player, myGUIs);
        }
        else
        {
            sugar(player, myGUIs);
        }
        
        
    }
    
    /*
     * Description: This is a private void method which will be the user going to get their fruits. here the user will get
     * the nice entertaining story of their journey, and then a choice whether they want to take this item or not.
     * After that, depending on where the user has already been in terms of item locations, they will be sent to the next item
     * required to collect all the items on the list. Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     */
    private void sugar(Player player, GameGUIs myGUIs)
    {
        //set the boolean to true since they have now gotten to the sugar path
        bolSugar = true;
        
        //declare a variable of type boolean to allow for the message "u sure ur done" to be asked again if the user clicks cancel
        boolean bolAskAgain;
            
        //declare a variable of type int to hold the response of the user from a JOptionPane YES_NO message box
        int intResponse;
        
        //declare a byte variable to take in the direction user wants to take from the options
        byte bytUserInput = -1;
        
        //declare a variable of type boolean to loop again if user chooses a option that doesn't exist
        boolean bolChoicesAgain = true;
        
        //code a do while loop to ask this question again if the user decides to click the cancel button on the confirm dialog message
        do
        {
            //output to user instructions and question
            //use a confirm dialog so user can answer yes or no
            intResponse = JOptionPane.showConfirmDialog(null, "You decide to march forward on the path, only to be horrified as you come across a panda"+
            " enjoying some sugar canes! 🐼\nW-wait... doesn't grandma's recipe call for sugar...Do we wrestle the panda?? Why of course not silly!"+
            " We can\njust ask it nicely! Would you like to ask the panda for some sugar cane?\n");
                
            //code an if statement to output certain things depending on the users response
            //first have an if for when the user has clicked "yes" - this will tell them if they won/lost/drew and update score
            //then call the end round method
            if(intResponse == JOptionPane.YES_OPTION)
            {
                JOptionPane.showMessageDialog(null, "\nYou approach the panda and ask it. Luckily I know how to speak panda so I translate. The panda"+
                " kindly wipes off the\nslobber from the cane and offers it to you! Now we have found an ingredient for grandma's cookie recipe! Here's"+
                "\n5 coins for your bravery (your list has now been updated)!");
            
                //update the coins to give them 5 more
                player.setshrCoins((short)(player.getshrCoins()+ FOUND_AWARD));
                
                //update the list to say that sugar has been found
                player.list.recipe[1][1] = "FOUND";
                  
                //update label
                myGUIs.updateLabels(player);
                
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
        
        JOptionPane.showMessageDialog(null, "Here is your list for your convinence: \n\n" + player.list);
        
        //code an if statement so depending on the places the user has visited for items, the next one would be decided
        if(bolFruit && bolEggs)
        {
            //call the helper private method that will be repetitive for other situations too
            lastTwoDestinations(player, myGUIs);
        }
        else if(bolFruit)
        {
            //call the sugar method to continue the journey
            eggs(player, myGUIs);
        }
        else if(bolEggs)
        {
            //call the fruit method to continue the journey
            fruits(player, myGUIs);
        }
        
        else
        {
            //runs this block while the input number isn't 1, 2, 3, 4 - error trapping
            do
            {
                //code a try and catch for error trapping
                try
                {
                    //ask user to choose from options
                    bytUserInput = Byte.parseByte(JOptionPane.showInputDialog("Where should we go next? \n1)Forward \n2)Backward\n3)Right\n4)Left"));
    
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
                        //call the method called fruits() which will give them them an option to pick it up or to leave it
                        fruits(player, myGUIs);
                        
                        //set boolean to true to loop again
                        bolChoicesAgain = false;
                    }break;
                    
                    case 2: 
                    {
                        //tell user that they can't do this
                        JOptionPane.showMessageDialog(null, "Oh no! You don't want to go backward, we must keep going! Please choose a different direction");
                        
                        //set boolean to true to loop the question again
                        bolChoicesAgain = true;
                    }break;
                    
                    case 3:
                    {    
                        //call the method called eggs() which will give them them an option to pick it up or to leave it
                        eggs(player, myGUIs);
                        
                        //set boolean to false to END LOOP
                        bolChoicesAgain = false;
                    }break;
                    
                    case 4:
                    {    
                        JOptionPane.showMessageDialog(null, "Oh no! It's a dead end! Please choose a different direction");
                        
                        //set boolean to false to END LOOP
                        bolChoicesAgain = true;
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
        
        
        
    }
    
    /*
     * Description: This is a private void method which will be the user going to get their fruits. here the user will get
     * the nice entertaining story of their journey, and then a choice whether they want to take this item or not.
     * After that, depending on where the user has already been in terms of item locations, they will be sent to the next item
     * required to collect all the items on the list. Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     */
    private void milk(Player player, GameGUIs myGUIs)
    {
        //set the boolean to true since they have now gotten to the milk path
        bolMilk = true;
        
        //declare a variable of type boolean to allow for the message "u sure ur done" to be asked again if the user clicks cancel
        boolean bolAskAgain;
            
        //declare a variable of type int to hold the response of the user from a JOptionPane YES_NO message box
        int intResponse;
        
        //code a do while loop to ask this question again if the user decides to click the cancel button on the confirm dialog message
        do
        {
            //output to user instructions and question
            //use a confirm dialog so user can answer yes or no
            intResponse = JOptionPane.showConfirmDialog(null, "As you continue walking along, you smell something foul. Yuck! Smells like... cow! Oh... cows..." + 
            "are you thinking\nwhat I'm thinking?? Milk!??? Oh I was thinking I could do a hamburger 🍔 right now but milk is good too! Would you\nlike"+
            " to go get some milk from the cow?\n");
                
            //code an if statement to output certain things depending on the users response
            //first have an if for when the user has clicked "yes" - this will tell them if they won/lost/drew and update score
            //then call the end round method
            if(intResponse == JOptionPane.YES_OPTION)
            {
                JOptionPane.showMessageDialog(null, "Yay! You got your milk 🥛, and I got my hamburger 🍔! It's a win win! Here's 5 gold coins (your list has now been updated)!\n");
            
                //update the coins to give them 5 more
                player.setshrCoins((short)(player.getshrCoins()+ FOUND_AWARD));
                
                //update the list to say that milk has been found
                player.list.recipe[4][1] = "FOUND";
                  
                myGUIs.updateLabels(player);
                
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
        
        //output info for user to see
        JOptionPane.showMessageDialog(null, "Here is your list for your convinence: \n\n" + player.list);
        
        //call the butter method, because I want them to go to butter right after they get the milk since they are connected
        butter(player, myGUIs);
        
        //code an if statement so depending on the places the user has visited for items, the next one would be decided
        if(bolFlour)
        {
            //call the method to check the ingredients to the list and see if the user got them all
            checkIngredients(player, myGUIs);
        }
        else
        {
            //call the flour() method to continue the scavenge
            flour(player, myGUIs);
        }
    }
    
    /*
     * Description: This is a private void method which will be the user going to get their fruits. here the user will get
     * the nice entertaining story of their journey, and then a choice whether they want to take this item or not.
     * After that, depending on where the user has already been in terms of item locations, they will be sent to the next item
     * required to collect all the items on the list. Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     */
    private void butter(Player player, GameGUIs myGUIs)
    {
        //set the boolean to true since they have now gotten to the butter path
        bolButter = true;
        
        //declare a variable of type boolean to allow for the message "u sure ur done" to be asked again if the user clicks cancel
        boolean bolAskAgain;
            
        //declare a variable of type int to hold the response of the user from a JOptionPane YES_NO message box
        int intResponse;
        
        //code a do while loop to ask this question again if the user decides to click the cancel button on the confirm dialog message
        do
        {
            //output to user instructions and question
            //use a confirm dialog so user can answer yes or no
            intResponse = JOptionPane.showConfirmDialog(null, "As you adventure on you find a small boy handing out free butter! Yum yum! My childhood was"+
            " butter on a stick!\nWould you like to take the butter?\n");
                
            //code an if statement to output certain things depending on the users response
            //first have an if for when the user has clicked "yes" - this will tell them if they won/lost/drew and update score
            //then call the end round method
            if(intResponse == JOptionPane.YES_OPTION)
            {
                //output message
                JOptionPane.showMessageDialog(null, "The boy hands you your butter and you were so excited you forgot to thank him! Either way, an"+
                " ingredient checked\nfor grandma's cookies! Here's 5 gold coins (your list has now been updated)\n");
            
                //update the coins to 5 more
                player.setshrCoins((short)(player.getshrCoins()+ FOUND_AWARD));            
                
                //update the list to say that butter has been found
                player.list.recipe[3][1] = "FOUND";
                  
                myGUIs.updateLabels(player);
                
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
                
        //output info for user to see
        JOptionPane.showMessageDialog(null, "Here is your list for your convinence: \n\n" + player.list);
    }
    
    /*
     * Description: This is a private void method which will be the user going to get their fruits. here the user will get
     * the nice entertaining story of their journey, and then a choice whether they want to take this item or not.
     * After that, depending on where the user has already been in terms of item locations, they will be sent to the next item
     * required to collect all the items on the list. Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     */
    private void flour(Player player, GameGUIs myGUIs)
    {
        //set the boolean to true since they have now gotten to the flour path
        bolFlour = true;
        
        //declare a variable of type string to hold the users response to questions
        String strUserResponse = "";
        
        //declare a variable of type boolean to allow for the message "u sure ur done" to be asked again if the user clicks cancel
        boolean bolAskAgain;
            
        //declare a variable of type int to hold the response of the user from a JOptionPane YES_NO message box
        int intResponse;
        
        //code a do while loop to ask this question again if the user decides to click the cancel button on the confirm dialog message
        do
        {
            //output to user instructions and question
            //use a confirm dialog so user can answer yes or no
            intResponse = JOptionPane.showConfirmDialog(null, "\nYou continue on to only find an old man holding some flour! 'FLOUR FOR 10 COINS', he"+
            " yells loudly. Pretty loud\nfor an old man don't you think? Anyways, I personally don't like the taste of plain flour but if you want some"+
            "\nyou can purchase it. Would you like to purchase the flour for 10 coins?");
                
            //code an if statement to output certain things depending on the users response
            //first have an if for when the user has clicked "yes" - this will tell them if they won/lost/drew and update score
            //then call the end round method
            if(intResponse == JOptionPane.YES_OPTION)
            {
                //code an if statement to make sure user has more than or equal to amount needed for flour
                if(player.getshrCoins()>=ITEM_COST)
                {
                    //decrease their shrCoins by 10 and tell them they purchased it - update their list accordingly
                    player.setshrCoins((byte)(player.getshrCoins() - ITEM_COST));    
                    
                    //output congrats to user
                    JOptionPane.showMessageDialog(null, "Wonderful! Turns out flour is pretty important for grandma's cookie recipe! "+
                    "You've received 5 gold coins!\n(your list has now been updated)");
                    
                    //update the coins to 5 more
                    player.setshrCoins((short)(player.getshrCoins()+ FOUND_AWARD));
                    
                    //update the list to say that flour has been purchased
                    player.list.recipe[2][1] = "PURCHASED";
                    
                    myGUIs.updateLabels(player);
                }
                else
                {
                    //tell them that they don't have enough coins
                    JOptionPane.showMessageDialog(null, "Sorry, you don't have enough coins to purchase flour");
                }
                  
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
        
        JOptionPane.showMessageDialog(null, "Here is your list for your convinence: \n\n" + player.list);
        
        //code an if statement so depending on the places the user has visited for items, the next one would be decided
        if(bolMilk)
        {
            //call the method to check the ingredients to the list and see if the user got them all
            checkIngredients(player, myGUIs);
        }
        else
        {
            //call the flour() method to continue the scavenge
            milk(player, myGUIs);
        }
        
        
    }
    
    /*
     * Description: This is a private void method which will give the user the choice for the final two destinations. It 
     * is in a method because it will be the same code reused for a couple of different locations to ensure they get
     * to this point. Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     */
    private void lastTwoDestinations(Player player, GameGUIs myGUIs)
    {
        //declare a byte variable to take in the direction user wants to take from the options
        byte bytUserInput = -1;

        //declare a variable of type boolean to loop again if user chooses a option that doesn't exist
        boolean bolChoicesAgain = true;
        
        //declare a variable of type string to hold the users response to questions
        String strUserResponse = "";
        
        //runs this block while the input number isn't 1, 2, 3, 4 - error trapping
        do
        {
            //code a try and catch for error trapping
            try
            {
                //ask user to choose from options
                bytUserInput = Byte.parseByte(JOptionPane.showInputDialog("Where should we go next? \n1)Forward \n2)Backward\n3)Right\n4)Left"));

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
                    //call the method called flour() which will give them them an option to pick it up or to leave it
                    flour(player, myGUIs);
                    
                    //set boolean to true to loop again
                    bolChoicesAgain = false;
                }break;
                
                case 2: 
                {
                    //tell user that they can't do this
                    JOptionPane.showMessageDialog(null, "Oh no! You don't want to go backward, we must keep going! Please choose a different direction");
                    
                    //set boolean to true to loop again
                    bolChoicesAgain = true;
                }break;
                
                case 3:
                {    
                    JOptionPane.showMessageDialog(null, "Oh no! It's a dead end! Please choose a different direction");
                    
                    //set boolean to true to loop again
                    bolChoicesAgain = true;
                }break;
                
                case 4:
                {    
                    //call the method called milk() which will give them them an option to pick it up or to leave it
                    milk(player, myGUIs);
                    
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
     * Description: This is a private void method which will check the user ingredients list status and if they are all found, then they win level,
     * if there is one missing, they get option to purchase, if they don't, then they lose level, and if they are missing more than one they also
     * lose the level. Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     */
    private void checkIngredients(Player player,GameGUIs myGUIs)
    {
        //declare a variable of type byte to count the number of missing items the user has
        byte bytMissing = 0;
        
        //declare a variable of type byte to hold the row of the missing item so I can check it as PURCHASED when they buy it
        byte bytMissingItemRow = -1;
        
        //code a for loop to loop through the second column in the list of ingredients to see what each of their status is. If it's all set to FOUND (meaning
        //bytMissing is still zero). Then move them to the next level. Otherwise, there will be a counter to count the number of times that its not set to 
        //FOUND to then see what should be done
        //code two embedded loops to output the 2D Array. First loop is through the rows and the second is through the columns - but only the second column
        for (byte i= 0;i<player.list.recipe.length;i++)
        {
            for(byte j = 1;j<player.list.recipe[0].length;j++)
            {
                //check that the item is NOT found or purchased (like the flour), if that's the case, then increment the missing items
                //variable 
                
                if(!player.list.recipe[i][j].equalsIgnoreCase("FOUND") && !player.list.recipe[i][j].equalsIgnoreCase("PURCHASED"))
                {
                    //increment the missing variable to one more
                    //and also send in the missing items row so if they purchase it, I set it to purchased on the list
                    bytMissingItemRow = i;
                    bytMissing++;
                }
                
            }
        }
        
        //code an if statement so if the number of missing items is more than one, to output that they lost the level. If they are missing one, then go 
        //through the process of allowing them to purchase their last item. And finally if they got all of them, then move them to the next level
        if(bytMissing == 1)
        {
            //declare a variable of type boolean to allow for the message "u sure ur done" to be asked again if the user clicks cancel
            boolean bolAskAgain;
                
            //declare a variable of type int to hold the response of the user from a JOptionPane YES_NO message box
            int intResponse;
            
            //code a do while loop to ask this question again if the user decides to click the cancel button on the confirm dialog message
            do
            {
                //output to user instructions and question
                //use a confirm dialog so user can answer yes or no
                intResponse = JOptionPane.showConfirmDialog(null, "You are missing an item! Would you like to purchase it for 10 gold coins?"+
                " (if you say no, you fail the level)");
                    
                //code an if statement to output certain things depending on the users response
                //first have an if for when the user has clicked "yes" - this will tell them if they won/lost/drew and update score
                //then call the end round method
                if(intResponse == JOptionPane.YES_OPTION)
                {
                    //call the private helper method to go through the purchasing process
                    purchaseItem(player, bytMissingItemRow, myGUIs);
                      
                    //set bolAskAgain to false (user chose an option no need to ask question again)
                    bolAskAgain = false;
                }
                //code an else if for when the user says no they are not done.
                //this will close the message and allow the user to continue as normal without removing any of their progress
                else if (intResponse == JOptionPane.NO_OPTION)
                {
                    //tell them they lose the level
                    JOptionPane.showMessageDialog(null, "You fail the level...");
                    
                    //tell the user they lost the level and call the private method to prompt them to retry the level or exit the game
                    exitOrRetry(player);
                    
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
        //if they are missing more than one item tell them and call the exit or retry method
        else if(bytMissing >1)
        {
            //tell them they lose the level
            JOptionPane.showMessageDialog(null, "Sorry, you are missing more than one item. You fail the level...");
            
            //call the private helper method to give them an option of either exiting the game or to retry the level
            exitOrRetry(player);
        }
        //if neither of these are the case, then that means the user got all the items and can move a level
        else
        {
            //tell them they won 
            JOptionPane.showMessageDialog(null, "You got all the needed ingredients for the cookies. YOU PASSED THE LEVEL and can move on to level 2!"+
            " Congrats :)");
            
            //INCREMENT THE LEVEL TO THE NEXT LEVEL HERE! ONLY IF THEY HAVE ALL THEIR INGREDIENTS
            player.setbytLevel((byte)2);
        }
    }
        
    /*
     * Description: This is a void method that i will override from the superclass, because there are different functions that I want to do for 
     * level one for this method than what is needed for level 2 and 3. Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     */
    @Override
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
                    //reset the information like coins and status on ingredients back to how they were before for next time
                    //call the method resetInfo()
                    resetInfo(player);
                    
                    //set the bolRetry to false since they don’t want to play again
                    bolRetry = false;
                    
                    //set boolean to false to exit loop
                    bolChoicesAgain = false;
                }break;
                
                case 2: 
                {
                    //reset the information like coins and status on ingredients back to how they were before so they can replay
                    //call method called resetInfo()
                    resetInfo(player);
                    
                    //set the bolRetry to true since they want to play again
                    bolRetry = true;
                    
                    //set boolean to false to exit loop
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
     * Description: This is a private void method that will allow for the players information to be reset back to missing for the 
     * list they have, and also the number coins to go back to 0 since they failed the level. Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     */
    private void resetInfo(Player player)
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
    }
    
    /*
     * Description: This is a private void method that will allow for the user to purchase an item when they are missing one. 
     * Taking in the player object to access info
     *
     * @author (Yasmin Mahdi)
     * @version (January 11, 2024)
     */
    private void purchaseItem(Player player, byte bytMissingItemRow, GameGUIs myGUIs)
    {
        //first check if they have enough money to purchase this item
        if(player.getshrCoins()>=10)
        {
            //decrease their shrCoins by 10 and tell them they purchased it - update their list accordingly
            player.setshrCoins((byte)(player.getshrCoins()-ITEM_COST));
            
            player.list.recipe[bytMissingItemRow][1] = "PURCHASED";
            
            //update label
            myGUIs.updateLabels(player);
            
            //output message to user telling them update is done
            JOptionPane.showMessageDialog(null, "You have successfully purchased the missing item. You can now move onto the next level!");
            
            //set the player.setbytLevel to 2
            player.setbytLevel((byte)2);
        }
        else
        {
            //tell them they don't have enough and give them call the exitOrRetry() method
            JOptionPane.showMessageDialog(null, "Sorry, you don't have enough coins to purchase the item, you have failed the level.");
            exitOrRetry(player);
            
        }
    }
}