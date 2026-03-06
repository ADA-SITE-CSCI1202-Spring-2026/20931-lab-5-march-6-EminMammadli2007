import java.util.Scanner;

public class Rectangle{
    int width;
    int height;

    public Rectangle(int w, int h){
        this.width = w;
        this.height = h;
    }

    public boolean equals(Object obj){
        Rectangle rect = (Rectangle) obj;
        //your code here
        if(rect.width == this.width && rect.height == this.height){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String [] args){
        Object o1 = new Rectangle(5, 10);
        Object o2 = new Rectangle(15, 10);
        Object o3 = new Rectangle(5,10);

        System.out.println(o1.equals(o2));
        System.out.println(o1.equals(o3));
    }
}