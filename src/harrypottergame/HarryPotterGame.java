/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package harrypottergame;

import characters.Harry;
import characters.Hermione;
import characters.Ron;
import spells.OculosReparo;
import spells.WingardiumLeviosa;


/**
 *
 * @author Estudiantes
 */
public class HarryPotterGame {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Harry harry = new Harry();
        Ron ron = new Ron();
        Hermione hermione = new Hermione();
        
        harry.castSpell();
        ron.castSpell();
        hermione.castSpell();
        
        System.out.println("\n Hermione cambia de hechizo");
        hermione.changeSpell(new WingardiumLeviosa());
        hermione.castSpell();
        
        System.out.println("\n Hermione cambia de hechizo");
        hermione.changeSpell(new OculosReparo());
        hermione.castSpell();
        
    }
    
}
