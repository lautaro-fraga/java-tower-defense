package towerDefense;

public class PlayerBase {
    private final Vec2D position;
    private int hp = 20;

    public PlayerBase(Vec2D position){
        this.position = position;
    }

    public Vec2D getPosition() {
        return position;
    }

    public int getHp() {
        return hp;
    }

    public boolean isDestroyed() {
        return hp == 0;
    }

    public void recieveDamage(int damage) {
         hp -= damage;
         if (hp < 0) {
             hp = 0;
         }
    }
}
