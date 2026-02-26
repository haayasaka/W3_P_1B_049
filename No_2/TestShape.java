public class TestShape {
    public static void main(String[] args) {
        System.out.println("=== Uji Class Shape ===");
        Shape s1 = new Shape();
        System.out.println("Shape default: " + s1.toString());
        System.out.println("Warna shape default: " + s1.getColor());
        System.out.println("Status terisi shape default: " + s1.isFilled());
        s1.setColor("biru");
        s1.setFilled(false);
        System.out.println("Shape setelah setter: " + s1.toString());

        Shape s2 = new Shape("merah", true);
        System.out.println("Shape parameter: " + s2.toString());
        System.out.println();

        System.out.println("=== Uji Class Circle ===");
        Circle c1 = new Circle();
        Circle c2 = new Circle(5.0);
        Circle c3 = new Circle(7.0, "kuning", true);
        System.out.println("Circle default: " + c1.toString());
        System.out.println("Circle radius saja: " + c2.toString());
        System.out.println("Circle lengkap: " + c3.toString());
        System.out.println("Radius c3: " + c3.getRadius());
        c3.setRadius(8.0);
        System.out.println("Radius c3 setelah setter: " + c3.getRadius());
        System.out.println("Luas c3: " + c3.getArea());
        System.out.println("Keliling c3: " + c3.getPerimeter());
        System.out.println();

        System.out.println("=== Uji Class Rectangle ===");
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(2.0, 3.0);
        Rectangle r3 = new Rectangle(4.0, 6.0, "hijau", false);
        System.out.println("Rectangle default: " + r1.toString());
        System.out.println("Rectangle ukuran saja: " + r2.toString());
        System.out.println("Rectangle lengkap: " + r3.toString());
        System.out.println("Lebar r3: " + r3.getWidth());
        System.out.println("Panjang r3: " + r3.getLength());
        r3.setWidth(5.0);
        r3.setLength(7.0);
        System.out.println("Rectangle r3 setelah setter: " + r3.toString());
        System.out.println("Luas r3: " + r3.getArea());
        System.out.println("Keliling r3: " + r3.getPerimeter());
        System.out.println();

        System.out.println("=== Uji Class Square ===");
        Square sq1 = new Square();
        Square sq2 = new Square(4.0);
        Square sq3 = new Square(6.0, "ungu", true);
        System.out.println("Square default: " + sq1.toString());
        System.out.println("Square side saja: " + sq2.toString());
        System.out.println("Square lengkap: " + sq3.toString());
        System.out.println("Sisi sq3: " + sq3.getSide());
        sq3.setSide(8.0);
        System.out.println("Square setelah setSide(8.0): " + sq3.toString());
        System.out.println("Luas sq3: " + sq3.getArea());
        System.out.println("Keliling sq3: " + sq3.getPerimeter());
        sq3.setLength(10.0);
        System.out.println("Square setelah setLength(10.0): " + sq3.toString());
        System.out.println("Lebar sq3 sekarang: " + sq3.getWidth());
        System.out.println("Panjang sq3 sekarang: " + sq3.getLength());
        sq3.setWidth(12.0);
        System.out.println("Square setelah setWidth(12.0): " + sq3.toString());
        System.out.println("Lebar sq3 sekarang: " + sq3.getWidth());
        System.out.println("Panjang sq3 sekarang: " + sq3.getLength());
    }
}
