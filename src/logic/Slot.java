package logic;

public enum Slot {
    VOID ('-'),
    SNAKE('o'),
    APPLE('à'), // esto debería ser un 2, pero lo pongo así de momento  
    WALL ('3');
    
    public final char repr;
    private Slot (char icon) {this.repr = icon;}
}