interface Resizable {
    void resizeWidth(int width);
    void resizeHeight(int height);
}

class Rectangle implements Resizable {

    int width = 10;
    int height = 5;

    public void resizeWidth(int width) {
        this.width = width;
    }

    public void resizeHeight(int height) {
        this.height = height;
    }

    void display() {
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
    }

    public static void main(String[] args) {

        Rectangle r = new Rectangle();

        System.out.println("Original Rectangle:");
        r.display();

        r.resizeWidth(20);
        r.resizeHeight(10);

        System.out.println("\nAfter Resizing:");
        r.display();
    }
}

/*
OUTPUT:
Original Rectangle:
Width: 10
Height: 5

After Resizing:
Width: 20
Height: 10
*/
