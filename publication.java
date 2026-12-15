
import java.util.Scanner;

class Publication {
    String title;
    double price;

    void setTitle(String t) {
        title = t;
    }

    void setPrice(double p) {
        price = p;
    }

    String getTitle() {
        return title;
    }

    double getPrice() {
        return price;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
    }
}

class Book extends Publication {
    int pageCount;

    void setPageCount(int p) {
        pageCount = p;
    }

    int getPageCount() {
        return pageCount;
    }

    void display() {
        super.display();
        System.out.println("Page Count: " + pageCount);
    }
}

class Tape extends Publication {
    int playingTime;

    void setPlayingTime(int t) {
        playingTime = t;
    }

    int getPlayingTime() {
        return playingTime;
    }

    void display() {
        super.display();
        System.out.println("Playing Time: " + playingTime + " minutes");
    }
}

 class runne{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Book b = new Book();

        System.out.println("Enter Book Details");

        System.out.print("Enter Title: ");
        b.setTitle(input.nextLine());

        System.out.print("Enter Price: ");
        b.setPrice(input.nextDouble());

        System.out.print("Enter Page Count: ");
        b.setPageCount(input.nextInt());

        input.nextLine();

        Tape t = new Tape();

        System.out.println("\nEnter Tape Details");

        System.out.print("Enter Title: ");
        t.setTitle(input.nextLine());

        System.out.print("Enter Price: ");
        t.setPrice(input.nextDouble());

        System.out.print("Enter Playing Time: ");
        t.setPlayingTime(input.nextInt());

        System.out.println("\nBook Information");
        b.display();

        System.out.println("\nTape Information");
        t.display();

        input.close();
    }
}
