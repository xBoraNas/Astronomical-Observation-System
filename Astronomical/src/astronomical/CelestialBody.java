/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package astronomical;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Bora
 */
public class CelestialBody {    
    
    private String celestialName;
    private String celestialCategory; 
    private int visibilityScore;
    private boolean riskStatus;
    private String orbitType;
    private int lastObservedYear;
    private final List<Integer> visibilityHistory;  
    
    /**
     * Constructor of CelestialBody
     * @param celestialName
     * @param celestialCategory
     * @param visibilityScore
     * @param riskStatus
     * @param orbitType
     * @param lastObservedYear 
     */
    public CelestialBody(String celestialName, String celestialCategory, int visibilityScore,boolean riskStatus,String orbitType,int lastObservedYear){
        this.celestialName=celestialName;
        this.celestialCategory=celestialCategory;
        this.visibilityScore=visibilityScore;
        this.riskStatus=riskStatus;
        this.orbitType=orbitType;
        this.lastObservedYear=lastObservedYear;
        this.visibilityHistory = new ArrayList<>(); 
        this.visibilityHistory.add(visibilityScore);
    }    
    
    
    public String getCelestialName() {
    return celestialName;
    }

    public void setCelestialName(String celestialName) {
        this.celestialName = celestialName;
    }

    public String getCelestialCategory() {
        return celestialCategory;
    }

    public void setCelestialCategory(String celestialCategory) {
        this.celestialCategory = celestialCategory;
    }

    public int getVisibilityScore() {
        return visibilityScore;
    }

    public boolean isRiskStatus() {
        return riskStatus;
    }

    public void setRiskStatus(boolean riskStatus) {
        this.riskStatus = riskStatus;
    }

    public String getOrbitType() {
        return orbitType;
    }

    public void setOrbitType(String orbitType) {
        this.orbitType = orbitType;
    }

    public int getLastObservedYear() {
        return lastObservedYear;
    }

    public void setLastObservedYear(int lastObservedYear) {
        this.lastObservedYear = lastObservedYear;
    }

    public List<Integer> getVisibilityHistory() {
        return visibilityHistory;
    }     
    
    
    /**
     * Updates the visibility score for the new year
     * Special orbits lose 5 points 
     */
    public void updateVisibility(){       
            if(this.orbitType.equalsIgnoreCase("elliptical") || this.orbitType.equalsIgnoreCase("irregular")){
                visibilityScore = Math.max(0, visibilityScore-5);
            }
            visibilityHistory.add(visibilityScore);              
    }
    
    /**
     * Checks if the body is obsolete
     * A body is obsolete if visibility stayed below 20 for 3 consecutive years
     * @return 
     */
    public boolean isObsolete(){
        if(visibilityHistory.size()<3){
            return false;
        }
        int size = visibilityHistory.size();
        return visibilityHistory.get(size-1)< 20 &&
               visibilityHistory.get(size-2)< 20 &&
               visibilityHistory.get(size-3)< 20 ;
    }
    
    
    /**
     * For irregular orbits, if visibility drops for 5 straight years, 
     * the body is no longer risky
     */
    public void updateRiskStatus(){
        if(!orbitType.equalsIgnoreCase("irregular") || visibilityHistory.size()<5){
            return;          
        }
        boolean isConstantlyDropping=true;
        int size = visibilityHistory.size();       
        
        for(int i = size-1;i>size -5;i--){
            if(this.visibilityHistory.get(i)>= this.visibilityHistory.get(i-1)){
                isConstantlyDropping=false;
                break;
            }
        }
        if(isConstantlyDropping){
            this.riskStatus=false;
        }      
    }
    
    /**
     * returns a String representation of the body object
     * @return 
     */
    @Override
    public String toString() {
        return "Name: " + celestialName + ", Category: " + celestialCategory + 
               ", Visibility: " + visibilityScore + ", Risk: " + riskStatus;
    }
    
}
