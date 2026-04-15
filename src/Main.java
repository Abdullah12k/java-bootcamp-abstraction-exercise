public class Main {
    public static void main(String[] args){

        Movie m1 = new Movie();
        Movie m2 = new Movie("Inception", 60 , "Nolan");

        m1.setName("JJk");
        m1.setPrice(150);
        m1.setDirector("Gege");


        System.out.println(m1.toString());
        System.out.println(m1.getDiscount());
        System.out.println(m1.getGift());

        System.out.println("===========================================================");

        System.out.println(m2.toString());
        System.out.println(m2.getDiscount());
        System.out.println(m2.getGift());

        System.out.println("===========================================================");

        Book b1 = new Book();
        Book b2 = new Book("java", 200, "Majd");

        b1.setName("math");
        b1.setPrice(0);
        b1.setAuthor("newton");

        System.out.println(b2.toString());
        System.out.println(b2.getDiscount());
        System.out.println(b2.getGift());

        System.out.println("===========================================================");

        System.out.println(b1.toString());
        System.out.println(b1.getDiscount());
        System.out.println(b2.getGift());


        System.out.println("===========================================================");
        MovablePoint p1 = new MovablePoint(10,9,0,80,56,90);
        MovablePoint p2 = new MovablePoint(3, 7,0, 21, 67, 14);

        System.out.println(p1.toString());
        p1.moveDown();
        p1.moveRight();
        p1.fly();
        p1.setZ(33);
        p1.descend();

        System.out.println(p1.toString());

        System.out.println("===========================================================");

        System.out.println(p2.toString());
        p2.moveUp();
        p2.moveLeft();
        p2.fly();
        System.out.println(p2.toString());

    }
}
