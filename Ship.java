package Final;

public class Ship {
    private int size;
    private int health;
    private CellCoords[] coords;

    public Ship(int size, CellCoords[] coords){
        this.size = size;
        this.health = size;
        this.coords = coords;
    }

    public int getHealth() {
        return health;
    }

    public CellCoords[] getCoords() {
        return coords;
    }

    public boolean takeDamage(){
        health --;
        if (health > 0){
            System.out.println("Попадание!");
            return false;
        }
        System.out.println("Утопил!");
        return true;
    }
}
