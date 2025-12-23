interface Resizable {
    void resizeWidth(int Width);
    void resizeHight(int Hight);

}

class Rectangle implements Resizable{
    int width;
    int height;

    Rectangle(int width,int height){
        this.width = width;
        this.height = height;
    }
    public int getwidth(){
        return width;
    }
    public int getHeight(){
        return height;

    }
    @Override
    public void resizeWidth(int width){
        this.width = width;
    }
    @Override
    public void resizeHight(int height){
        this.height = height;
    }
    public void display(){
        System.out.println("Rectangle - WIdth : "+width+", Height :"+ height);

    }
}

public class Main{
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(10,5);
        System.out.println("Original Dimentiions");
        rectangle.display();
        rectangle.resizeHight(12);
        rectangle.resizeWidth(3);
        System.out.println("\n Resized Dimention");
        rectangle.display();
        
    }
}