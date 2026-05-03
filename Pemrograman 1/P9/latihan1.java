package P9;

class line {

    // Menggunakan variabel private yang akan dipanggil melalui 'this'
    private final double x1;
    private final double x2;
    private final double y1;
    private final double y2;

    public line(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    // Memperbaiki penulisan getLength (dari Lenght) agar standar
    public double getLength() {
        // Menggunakan 'this' secara eksplisit agar VS Code tahu field ini digunakan
        double dx = this.x2 - this.x1;
        double dy = this.y2 - this.y1;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // Memperbaiki logika isGreater: dari == menjadi >
    public boolean isGreater(Object a, Object b) {
        return ((line) a).getLength() > ((line) b).getLength();
    }

    public boolean isLess(Object a, Object b) {
        return ((line) a).getLength() < ((line) b).getLength();
    }

    public boolean isEqual(Object a, Object b) {
        return ((line) a).getLength() == ((line) b).getLength();
    }
}

public class latihan1 {
    public static void main(String [] args) {
        // Urutan parameter disesuaikan: x1, y1, x2, y2
        line line1 = new line(0, 3, 0, 4);
        line line2 = new line(0, 6, 0, 8);

        System.out.println("Panjang Line 1: " + line1.getLength());
        System.out.println("Panjang Line 2: " + line2.getLength());

        System.out.println("Line 1 > Line 2 ? " + line1.isGreater(line1, line2));
        System.out.println("Line 1 < Line 2 ? " + line1.isLess(line1, line2));
        System.out.println("Line 1 == Line 2 ? " + line1.isEqual(line1, line2));
    }
}