public class MovablePoint implements Movable {
    private int x;
    private int y;
    private int z; // i add this variable to control height and depth
    private int xSpeed;
    private int ySpeed;
    private int zHeight;


    public MovablePoint(int x, int y, int z, int xSpeed, int ySpeed, int zHeight) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
        this.zHeight = zHeight;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setxSpeed(int xSpeed) {
        this.xSpeed = xSpeed;
    }

    public void setySpeed(int ySpeed) {
        this.ySpeed = ySpeed;
    }

    public void setZ(int z) {
        this.z = z;
    }
    public void setzHeight(int zHeight) {
        this.zHeight = zHeight;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getZ() {
        return z;
    }

    public int getxSpeed() {
        return xSpeed;
    }

    public int getySpeed() {
        return ySpeed;
    }

    public int getzHeight() {
        return zHeight;
    }

    @Override
    public void moveUp() {
        y += ySpeed;
    }

    @Override
    public void moveDown() {
        y -= ySpeed;
    }
    @Override
    public void moveLeft () {
        x += xSpeed;
    }
    @Override
    public void moveRight () {
        x-=xSpeed;
    }

    @Override
    public void fly() { // i added this method to control the height
        z += zHeight;
    }

    @Override
    public void descend() { // i add this method to control the depth
        z -= zHeight;
    }


    @Override
    public String toString() {
        return "x: " + x + " y: " + y +" z: "+ z + " x speed: " + xSpeed + " y speed: " + ySpeed;
    }
}

