package towerDefense;

public class Vec2D {
    private double x;
    private double y;

    public Vec2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return this.x;
    }
    public double getY() {
        return this.y;
    }

    public void set(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void add(Vec2D v) {
        this.x += v.x;
        this.y += v.y;
    }

    public double distanceTo(Vec2D other) {
        double dx = other.x - this.x;
        double dy = other.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public Vec2D copy() {
        return new Vec2D(this.x, this.y);
    }

    public void subtract(Vec2D v) {
        this.x -= v.x;
        this.y -= v.y;
    }

    public void multiply(double m) {
        this.x *= m;
        this.y *= m;
    }

    public double length() {
        return Math.sqrt(x * x + y * y);
    }

    public void normalize() {
        double currentLength = this.length();
        if (currentLength == 0) {return;}
        this.x /= currentLength;
        this.y /= currentLength;
    }
}