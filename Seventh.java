interface Resizable {
    void resizewdith(int width);
    void resizeheight(int height);
}
class Rectangle implements Resizable {
    int width;
    int height;
    Rectangle(int width , int height){
        this.width = width;
        this.height = height;
    }
    public int getWidth() { 
        return width;
    }
    public int getHeight() {
        return height;
    }
    @Override
    public void resizewdith(int width) {
        this.width = width;
    }
    @Override
    public void resizeheight(int height) {
        this.height = height;
    }       
    public void display(){
        System.out.println("Width: " + width + ", Height: " + height);
    }
}

public class Seventh {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(10, 20);
        System.out.println("Before Resizing:");
        rect.display();
        
        rect.resizewdith(30);
        rect.resizeheight(40);
        
        System.out.println("After Resizing:");
        rect.display();
    }
}