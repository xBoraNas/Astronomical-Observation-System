/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package astronomical;

/**
 *
 * @author Bora
 */
public class Main {
    
    public static void main(String[] args){
    Astronomical observatory = new Astronomical();
    observatory.registerBody(new CelestialBody("Mars", "Planet", 85, true, "stable", 2023));
    observatory.registerBody(new CelestialBody("Halley", "Comet", 60, true, "elliptical", 2021));
    observatory.registerBody(new CelestialBody("Vega", "Star", 95, false, "stable", 2024));
    observatory.registerBody(new CelestialBody("X-12", "Asteroid", 40, true, "irregular", 2022));
    observatory.registerBody(new CelestialBody("Nebula-7", "Nebula", 30, false, "elliptical", 2020));
    observatory.registerBody(new CelestialBody("Comet Z", "Comet", 25, true, "irregular", 2023));
    
    System.out.println("=== YEARLY UPDATES ===");
        for (int i = 1; i <= 5; i++) {
            observatory.updateYear();
            System.out.println("Year " + observatory.yearCounter + " updated.");
        }
        
    System.out.println();
    System.out.println("=== MOST VISIBLE BODY ===");
    System.out.println(observatory.mostVisibleBody());
    
    System.out.println();
    System.out.println("=== RISKY BODIES ===");
    System.out.println(observatory.riskyBodies());
    
    System.out.println();
    System.out.println("=== MOST VISIBLE RISKY BODY ===");
    System.out.println(observatory.mostVisibleRiskyBody());    

    System.out.println();
    System.out.println("=== AVERAGE VISIBILITY ===");
    System.out.println(observatory.averageVisibility());
   
    }
    
}
