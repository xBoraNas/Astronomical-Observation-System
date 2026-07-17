/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package astronomical;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Bora
 */
public class Astronomical {

    public int yearCounter;    
    public List<CelestialBody> celestialBodies;
    
    
    /**
     * Constructor of the Astronomical class
     */
    public Astronomical(){
        this.celestialBodies= new ArrayList<>();  
    }
      
    /**
     * Registers celestial bodies to observatory
     * @param body 
     */  
    public void registerBody(CelestialBody body){
        celestialBodies.add(body);
    }
    
    /**
     * Advances the simulation by one year
     * Updates visibility and risk status for each body
     * Removes bodies that become obsolete
     */
    public void updateYear(){
        this.yearCounter++;
        
        celestialBodies.removeIf(body -> {
            body.updateVisibility();
            body.updateRiskStatus();
            
            return body.isObsolete();
            
        });
    }
                
                
    /**
     * Finds the highest visibility score celestial
     * @return 
     */
    public CelestialBody mostVisibleBody(){ 
        if(celestialBodies.isEmpty()){
            return null;
        }
        CelestialBody mostVisible = celestialBodies.get(0);
        for(CelestialBody cbody : celestialBodies){
            if(cbody.getVisibilityScore()>mostVisible.getVisibilityScore()){
                mostVisible=cbody;
            }
        }
        return mostVisible;  
    }
    
    
    /**
     * Returns a list of all celestial bodies marked as risky
     * @return 
     */
    public List<CelestialBody> riskyBodies(){
        return celestialBodies.stream()
                .filter(body -> body.isRiskStatus())
                .toList();
    }
    
    
    /**
     * Finds the most visible celestial body among the risky ones
     * @return the most visible risky body, or return null
     */
    public CelestialBody mostVisibleRiskyBody(){
        List<CelestialBody> risky = riskyBodies();
        if(risky.isEmpty()){
            return null;
        }
        CelestialBody mostVisible = risky.get(0);
        for(CelestialBody body:risky){
            if(body.getVisibilityScore()> mostVisible.getVisibilityScore()){
                mostVisible=body;
            }
        }
        return mostVisible;
    }
    
    
    /**
     * Calculates the average of celestial bodies visibility
     * If there is no bodies return 0
     * @return 
     */
    public double averageVisibility(){
        if(celestialBodies.isEmpty()){
            return 0;
        }
        int total=0;
        for(CelestialBody body: celestialBodies){
            total+=body.getVisibilityScore();
        }
        return total / (double)celestialBodies.size();
    }
    
}
