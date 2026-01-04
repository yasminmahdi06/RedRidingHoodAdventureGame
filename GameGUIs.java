/**
 * Description: This class will hold the GUIs of the game like the buttons, and labels and also have the logic behind the button
 * clicks and the whole logic behind how the game will run by calling/creating classes, and required information from them. 
 * This class will be called to the test class (YasminRedRidingHoodGame), and create the object 
 *
 * @author (Yasmin Mahdi)
 * @version (Jan 17 2024)
 */

//import everything in swing to access all types of GUIs(this includes buttons, frames, radio buttons, checkboxes, etc)
import javax.swing.*;

//import the awt so we could give a layout for the frame - and also give colours
import java.awt.*;

//import the io from java library to use file IO (file reading/writing) and the scanner for user input
import java.io.*;

public class GameGUIs
{
    //declare the instance variable for the frame and name my copy of it - this will automatically make the instance variable 
    //public so it can be used in other classes - not just this one
    JFrame myFrame;
    
    //declare the instance variable for a JLabel to have the greeting message "Welcome to..."
    JLabel lblWelcome;
            
    //declare the instance variable for a JLabel to hold the users information like coins, name and cookies to see
    JLabel lblInformation = new JLabel();
       
    //declare the instance variable for a JLabel to have the title of the game
    JLabel lblTitle;
    
    //declare an instance variable for the button start to begin the levels - initialize the button to say "START"
    //THESE BUTTONS ARE FOR SHOW
    JButton btnStart = new JButton("START");
    
    //declare an instance variable for the button "Instructions" which will initialize the button to say "Instructions"
    //this will be a helpful button that when clicked will output to the user the instructions again if they forget
    JButton btnInstructions = new JButton("Instructions");
          
    //declare an instance variable for the button that will hold the image - for creativity
    //THESE BUTTONS ARE FOR SHOW
    JButton btnImage = new JButton();
    
    /*
     * Description: This is a contructor to construct the GUIs and set the labels, buttons, their position, color
     * etc, all here.
     *
     * @author (Yasmin Mahdi)
     * @version (January 17, 2024)
     */
    public GameGUIs(Player player)
    {                
        //initialize the frame - and set the title
        this.myFrame = new JFrame("The Red Riding Hood Adventure Game! By: Yasmin Mahdi");
        
        //set the frame colour to a RGB colour of my choice :)
        //the .getContentPane() referances the content panel that I want to colour on the jFrame
        myFrame.getContentPane().setBackground(new java.awt.Color(249, 152, 152, 100));
        
        //set the layout of the frame to null
        myFrame.setLayout(null);                
        
        //set the frame to be full screen when the game is launched
        myFrame.setExtendedState(JFrame.MAXIMIZED_BOTH); 
        
        //intialize the label to the title of the game
        lblTitle = new JLabel("The Red Riding Hood Adventure Game!");
        
        //intialize the label to the say welcome
        lblWelcome = new JLabel("Welcome to...");
        
        //set the size of the lblTitle that outputs the title to be bigger
        lblTitle.setFont(new Font("Verdana", Font.PLAIN, 35));
        
        //set the size of the lblWelcome 
        lblWelcome.setFont(new Font("Verdana", Font.PLAIN, 25));
        
        //make a bounds for the lblTitle on the frame - location and width and height
        lblTitle.setBounds(430, 115, 750, 100);
        
        //make a bounds for the lblWelcome on the frame - location and width and height
        lblWelcome.setBounds(430, 65, 750, 100);
        
        //add the title and welcome label to frame
        myFrame.add(lblTitle);
        myFrame.add(lblWelcome);
        
        //initialize the card image to the btnCardImage button
        btnImage.setIcon(new ImageIcon("RedRidingHood.jpg"));
                
        //make a bounds for the btnImage on the frame - location and width and height
        btnImage.setBounds(435,200, 500, 365);
        
        //set the colour of the btnImage to match the colour of the frame
        btnImage.setBackground(new java.awt.Color(249, 152, 152, 100));
        
        //set the border of the button holding the image to null, because I dont want it
        btnImage.setBorder(null);
        
        //add the gif (in button) to the frame, 
        myFrame.add(btnImage);
        
        //set the bounds of the btnInstructions button  - location and width and height
        btnInstructions.setBounds(1000,510, 135, 50);
        
        //set the colour of the btnInstructions button 
        btnInstructions.setBackground(new java.awt.Color(233, 237, 238, 100));
        
        //set font and size of btnInstructions
        btnInstructions.setFont(new Font("Dialog", Font.PLAIN, 16));
        
        //add the instructions button to the frame
        myFrame.add(btnInstructions);
        
        //set the bounds of the getCard button  - location and width and height
        btnStart.setBounds(1000,230, 140, 60);
        
        //set the colour of the btnGetCard button 
        btnStart.setBackground(new java.awt.Color(151, 217, 181, 100));
        
        //set font and size to the btnStart button - to be bigger
        btnStart.setFont(new Font("Dialog", Font.PLAIN, 27));
        
        //add the buttons get the start game to the frame
        myFrame.add(btnStart);
        
        //set the location of the label holding the user's score
        lblInformation.setBounds(650, -132, 1000, 500);
        
        //set the size of the label that outputs the information big
        lblInformation.setFont(new Font("Verdana", Font.BOLD, 20));
        
        //output the player name, coin count, and cookie number for their use!
        lblInformation.setText(player.toString());
        
        //add the label that holds user info to the frame
        myFrame.add(lblInformation);
        
        //set size of the frame
        myFrame.setSize(1500,1500);
                        
        //set visibility of frame to true so we could see it
        myFrame.setVisible(true);
        
    }
    
    /*
     * Description: This will be a public void method to be accessed in other classes to update the label holding info
     * everytime info has  been updated like coins, etc.
     * @author (Yasmin Mahdi)
     * @version (January 17, 2024)
     */
    public void updateLabels(Player player)
    {
        lblInformation.setText(player.toString());
    }
}