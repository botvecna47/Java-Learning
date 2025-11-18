interface Drawable { void draw(); default void info(){ System.out.println("Generic"); } static Drawable of(Runnable r){ return ()->r.run(); } }
abstract class Shape { abstract double area(); }
class Circle extends Shape implements Drawable { double r; Circle(double r){this.r=r;} double area(){ return Math.PI*r*r; } public void draw(){ System.out.println("Circle:"+area()); } }
public class AbstractionDemo { public static void main(String[] args){ Drawable d = new Circle(2); d.draw(); d.info(); } }
