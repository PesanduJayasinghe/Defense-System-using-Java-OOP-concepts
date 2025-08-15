/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import java.util.ArrayList;
import Interfaces.UpdateAreaandSliderAndMessageSend;



/**
 *
 * @author mpesa
 */
public class ComponentAdd{
    
    private ArrayList <UpdateAreaandSliderAndMessageSend> componentList=new ArrayList<>();
    private int sliderValue;
    private int area;

    public void addInterface(UpdateAreaandSliderAndMessageSend newInterface){
        componentList.add(newInterface);
    }
    
    public void removeInterface(UpdateAreaandSliderAndMessageSend newInterface){
        componentList.remove(newInterface);
    }


    public void clear(int area) {
       if(this.area!=area){
        this.area=area;
        updateAreaClear();
       }
    }
       
    

    public void sliderChange(int sliderValue) {
        if(this.sliderValue!=sliderValue){
            this.sliderValue=sliderValue;
            updateSliderChange();
        }
    }
    
    public void updateSliderChange(){
        for(UpdateAreaandSliderAndMessageSend components: componentList){
            components.update( sliderValue);
        }
    }
    
    public void updateAreaClear(){
        for(UpdateAreaandSliderAndMessageSend components: componentList){
            components.setAreaClear( area);
        }
    }
    
    public ArrayList<UpdateAreaandSliderAndMessageSend> getComponentList(){
        return componentList;
    }

    
    public void sendMessage(String message) {
       for (UpdateAreaandSliderAndMessageSend chatWindow : componentList) {
            chatWindow.setMessage(message);
        }
    }
   
}
