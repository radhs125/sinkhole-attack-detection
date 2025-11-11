/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sinkholeattackdetection;

/**
 *
 * @author Elcot
 */

public class Main {
    public static void main(String[] args) 
    {                
        try
        {                    
            //UIManager.setLookAndFeel("com.jtattoo.plaf.hifi.HiFiLookAndFeel");

            MainFrame mf=new MainFrame();
            mf.setTitle("Admin Frame");
            mf.setVisible(true);
            mf.setResizable(false);
        }
        catch (Exception ex)
        {
            
        }        
    }
}
