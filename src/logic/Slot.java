package logic;

public enum Slot {
    VOID ('-'),
    SNAKE('o'),
    APPLE('à'), // esto debería ser un 2, pero lo pongo así de momento  
    WALL ('3');
    
    public final char repr;
    private Slot (char icon) {this.repr = icon;}

    //todo  Puede que elimine este enum y delegue los ids a las respectivas entidades de slot.
    //todo Haré una rama de erencia EntitySlot de la que hereden Snake Fruits y Void. O no sé...
}