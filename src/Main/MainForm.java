/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import GUI.Helicopter;
import GUI.Tank;
import GUI.Submarine;
import GUI.CenterUnit;
/**
 *
 * @author mpesa
 */
public class MainForm {

    
    public static void main(String args[]) {
        
        ComponentAdd options=new ComponentAdd();
        
          
        options.addInterface(new Helicopter(options));
        options.addInterface(new Tank(options));
        options.addInterface(new Submarine(options));
        CenterUnit center = new CenterUnit(options);
        options.addInterface(center);
        center.setVisible(true);


    }
}
