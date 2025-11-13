package h3;

public class H3_main {
    public static void main(String[] args) {
        float celsiusFloat = 15.0f;
        float fahrenheitFloat = celsiusFloat * 9f / 5f + 32f;
        System.out.println("Float: " + fahrenheitFloat);

        double celsiusDouble = 1.7;
        double fahrenheitDouble = celsiusDouble * 9.0 / 5.0 + 32.0;
        System.out.println("Double: " + fahrenheitDouble);
    }
}