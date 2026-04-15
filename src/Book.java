public class Book extends Product{

    private String author;


    public Book() {
        super();
    }

    public Book(String name, double price, String author) {
        super(name, price);
        this.author = author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public double getDiscount() {
        final double discount = 0.60;
        return this.getPrice() - (this.getPrice() * discount);
    }

    @Override
    String getGift() { // just for gift nothing more
        return "thank you for buying take a pen";
    }


    @Override
    public String toString() {
        return "Name: " + this.getName() + "\nPrice: " + this.getPrice() + "\nAuthor: " + this.getAuthor() ;
    }
}
