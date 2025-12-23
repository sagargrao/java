class Outer{
    void display(){
        System.out.println("Outer CLass - Display Method");

        Inner inner = new Inner();
        inner.display();
    }
    class Inner{
        void display(){
            System.out.println("Inner- Display method");
        }
    }
}
public class main8{
    public static void main(String[] args) {
        Outer outer = new Outer();
        outer.display();
    }
}