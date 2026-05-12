package lab6;

public class Task3 {
    private double volume;

    public double getVolume() {
        return volume;
    }

    protected void setVolume(double volume) {
        this.volume = volume;
    }

    public static class SolidOfRevolution extends Task3 {
        private double radius;
        
        public double getRadius() { return radius; }
        protected void setRadius(double radius) { this.radius = radius; }
    }

    public static class Cylinder extends SolidOfRevolution {
        private double height;
        
        public Cylinder(double radius, double height) {
            setRadius(radius);
            this.height = height;
            setVolume(Math.PI * radius * radius * height);
        }
        
        public double getHeight() { return height; }
    }

    public static class Ball extends SolidOfRevolution {
        public Ball(double radius) {
            setRadius(radius);
            setVolume((4.0 / 3.0) * Math.PI * Math.pow(radius, 3));
        }
    }

    public static class Pyramid extends Task3 {
        private double s;
        private double h;
        
        public Pyramid(double s, double h) {
            this.s = s;
            this.h = h;
            setVolume((1.0 / 3.0) * s * h);
        }
        
        public double getS() { return s; }
        public double getH() { return h; }
    }
}