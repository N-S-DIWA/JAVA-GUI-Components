//  The Limitation of DialogBox is that we cannot see more than 1 DIALOG BOX at a time !!!!
// Hence at that time JFRAME Comes into Picture


//    1.   showMessageDialog(): Displays a simple message dialog.
//    2.   showInputDialog(): Prompts the user for text input.
//    3.   showConfirmDialog(): Presents a confirmation dialog with options like Yes, No, or Cancel.
//    4.   showOptionDialog(): Provides the most flexible dialog, allowing custom buttons and icons.

import javax.swing.JOptionPane;

public class JOptionPaneExample {
    public static void main(String[] args){
        // // InputDialog Box ->
        // String str = JOptionPane.showInputDialog("Please enter Your Name");
        // System.out.println(str);

        // String name = JOptionPane.showInputDialog("Enter your name : ");
            //  Message Dialog Box ->
        // JOptionPane.showMessageDialog(null, "Your name is -> "+ name + " !");

        // Confirm Dialog Box  [ COMBINATION OF INPUT AND OUTPUT DIALOG BOX ] -- >

        int choice = JOptionPane.showConfirmDialog(null, "Do you want to save changes ?", "Confirmation Box", JOptionPane.YES_NO_CANCEL_OPTION);
        
        if(choice == JOptionPane.YES_OPTION){
            JOptionPane.showMessageDialog(null, "You Selected YES !");
        }
        else if(choice == JOptionPane.NO_OPTION){
            JOptionPane.showMessageDialog(null, "You Selected NO !");
        }
        else{
            JOptionPane.showMessageDialog(null,"You Selected Cancel !");
        }

    }
}
