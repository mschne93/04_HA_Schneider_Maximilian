package h1;

public class H1_main {
    public static void main(String[] args) {
        int zone = 4;

        double price = switch (zone) {
            case 1 -> 2.00;
            case 2 -> 2.35;
            case 3, 4 -> 2.85;
            case 5 -> 3.55;
            default ->
                    4.00;
        };
        System.out.printf("Zone: "+zone+" -> Preis: %.2f €%n",price);

    }
}
