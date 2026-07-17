/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package astronomical;

import java.util.Arrays;
import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Bora
 */
public class AstronomicalTest {
    private Astronomical observatory;
    private CelestialBody mars;
    private CelestialBody halley;
    private CelestialBody vega;
    private CelestialBody x_12;
    private CelestialBody nebula_7;
    private CelestialBody comet_z;
    
    public AstronomicalTest() {
    }
    
    @Before
    public void setUp() {
    observatory = new Astronomical();
    
    mars = new CelestialBody("Mars", "Planet", 85, true, "stable", 2023);
    halley = new CelestialBody("Halley", "Comet", 60, true, "elliptical", 2021);
    vega = new CelestialBody("Vega", "Star", 95, false, "stable", 2024);
    x_12 = new CelestialBody("X-12", "Asteroid", 40, true, "irregular", 2022);
    nebula_7 = new CelestialBody("Nebula-7", "Nebula", 30, false, "elliptical", 2020);
    comet_z = new CelestialBody("Comet Z", "Comet", 25, true, "irregular", 2023);
    
    observatory.registerBody(mars);
    observatory.registerBody(halley);
    observatory.registerBody(vega);
    observatory.registerBody(x_12);
    observatory.registerBody(nebula_7);
    observatory.registerBody(comet_z);
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of registerBody method, of class Astronomical.
     */
    @Test
    public void testRegisterBody() {
        System.out.println("registerBody");
        CelestialBody body = new CelestialBody("Vega", "Star", 95, false, "stable", 2024);
        Astronomical instance = new Astronomical();
        instance.registerBody(body);  
    }

    /**
     * Test of updateYear method, of class Astronomical.
     */
    @Test
    public void testUpdateYear() {
        System.out.println("updateYear");
        Astronomical instance = new Astronomical();
        instance.updateYear();
    }

    /**
     * Test of mostVisibleBody method, of class Astronomical.
     */
    @Test
    public void testMostVisibleBody() {
        System.out.println("mostVisibleBody");
        CelestialBody expResult = vega;
        CelestialBody result = observatory.mostVisibleBody();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of riskyBodies method, of class Astronomical.
     */
    @Test
    public void testRiskyBodies() {
        System.out.println("riskyBodies");
        List<CelestialBody> expResult = Arrays.asList(mars, halley, x_12, comet_z);
        List<CelestialBody> result = observatory.riskyBodies();
        assertEquals(expResult, result);
    }

    /**
     * Test of mostVisibleRiskyBody method, of class Astronomical.
     */
    @Test
    public void testMostVisibleRiskyBody() {
        System.out.println("mostVisibleRiskyBody");
        CelestialBody expResult = mars;
        CelestialBody result = observatory.mostVisibleRiskyBody();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of averageVisibility method, of class Astronomical.
     */
    @Test
    public void testAverageVisibility() {
        System.out.println("averageVisibility");
        double expResult = 57.5;
        double result = observatory.averageVisibility();
        assertEquals(expResult, result, 57.5);
        
    }
    
}
