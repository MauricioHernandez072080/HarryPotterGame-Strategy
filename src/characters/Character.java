/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package characters;
import spells.Spell;

public class Character {
    
    private String name;
    private Spell spell;
    
    public Character (String name, Spell spell){
        
        this.name = name;
        this.spell = spell;
    }
    
    public void castSpell(){
        
        System.out.println("\n" + name + "Lanza Hechizo:");
        spell.execute();
    
    }
    
    public void changeSpell(Spell newSpell){
        
        this.spell = newSpell;
        System.out.println(name + " a cambiado de hechizo");
    }
    
    public String getName(){
        return name;
    }

}
