
class Computer {
    int wordSize;
    int memorySize;
    int storageSize;
    double speed;

    Computer() {
        wordSize = 0;
        memorySize = 0;
        storageSize = 0;
        speed = 0;
    }

    Computer(int w, int m, int s, double sp) {
        wordSize = w;
        memorySize = m;
        storageSize = s;
        speed = sp;
    }

    void display() {
        System.out.println("Word Size: " + wordSize + " bits");
        System.out.println("Memory Size: " + memorySize + " MB");
        System.out.println("Storage Size: " + storageSize + " MB");
        System.out.println("Speed: " + speed + " MHz");
    }
}

class Laptop extends Computer {
    double length;
    double width;
    double height;
    double weight;

    Laptop() {
        super();
        length = 0;
        width = 0;
        height = 0;
        weight = 0;
    }

    Laptop(int w, int m, int s, double sp,
           double l, double wi, double h, double we) {

        super(w, m, s, sp);

        length = l;
        width = wi;
        height = h;
        weight = we;
    }

    void display() {
        super.display();

        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Weight: " + weight);
    }
}

 class runn {
    public static void main(String[] args) {

        Laptop l = new Laptop(64, 8192, 512000, 2400,
                35.5, 24.5, 2.0, 1.8);

        System.out.println("Laptop Details");

        l.display();
    }
}
