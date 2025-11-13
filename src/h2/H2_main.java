package h2;

public class H2_main {
    public static void main(String[] args) {
        int input = 10; //0, 1, 10, 11
        boolean x, y, a, b, c;

        x = (input == 10 || input == 11);
        y = (input == 11 || input == 1);

        boolean E1 = x;
        boolean E2 = y;
        boolean E3 = (x != y);

        a = (E1 && E2);
        b = (E1 || E3);

        if (x && y) {
            c = false;
        } else if (x && !y) {
            c = true;
        } else if (!x && y) {
            c = false;
        } else {
            c = true;
        }

        System.out.printf("input: "+input+" x:" +x+" y:" +y+" a:"+ a+ " b:"+b+ " c:" +c);
    }
}