public class Movie extends Product{
    private String director;

    public Movie(){
        super();
    }

    public Movie(String name, double price, String director) {
        super(name, price);
        this.director = director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getDirector() {
        return director;
    }

    @Override
    public double getDiscount() {
        final double discount = 0.30;
        return this.getPrice() - (this.getPrice() * discount);
    }

    @Override
    String getGift() {
        return "Thank you for buying take a Popcorn";
    }


    @Override
    public String toString() {
        return "Name: " + this.getName() + "\nPrice: " + this.getPrice() + "\nDirector: " + this.getDirector() ;
    }
}
