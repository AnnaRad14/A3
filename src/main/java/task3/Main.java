package task3;

public class Main {
    public static void main(String[] args) {

        String text = "І все на світі треба пережити. І кожен фініш – це, по суті, старт";

        int middle = text.length() / 2;

        String part1 = text.substring(0, middle);
        String part2 = text.substring(middle);

        System.out.println("Перша частина:");
        System.out.println(part1);

        System.out.println("\nДруга частина:");
        System.out.println(part2);
    }
}
