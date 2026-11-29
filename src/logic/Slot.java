package logic;

public enum Slot {
    VOID ('-'),
    SNAKE('o'),
    APPLE('2'),  
    WALL ('3');
    
    public final char repr;

    Slot (char icon) {
        this.repr = icon;
    }
}