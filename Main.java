import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Інформація про примітивні типи даних:\n");

        System.out.println("byte: розмір = " + Byte.SIZE + " біт, мінімум = " + Byte.MIN_VALUE + ", максимум = " + Byte.MAX_VALUE);
        System.out.println("short: розмір = " + Short.SIZE + " біт, мінімум = " + Short.MIN_VALUE + ", максимум = " + Short.MAX_VALUE);
        System.out.println("int: розмір = " + Integer.SIZE + " біт, мінімум = " + Integer.MIN_VALUE + ", максимум = " + Integer.MAX_VALUE);
        System.out.println("long: розмір = " + Long.SIZE + " біт, мінімум = " + Long.MIN_VALUE + ", максимум = " + Long.MAX_VALUE);
        System.out.println("float: розмір = " + Float.SIZE + " біт, мінімум = " + (-Float.MAX_VALUE) + ", максимум = " + Float.MAX_VALUE);
        System.out.println("double: розмір = " + Double.SIZE + " біт, мінімум = " + (-Double.MAX_VALUE) + ", максимум = " + Double.MAX_VALUE);
        System.out.println("char: розмір = " + Character.SIZE + " біт, мінімум = " + (int) Character.MIN_VALUE + ", максимум = " + (int) Character.MAX_VALUE);
        System.out.println("boolean: розмір залежить від JVM, мінімум = false, максимум = true");

        try (Scanner scanner = new Scanner(System.in)) {
            try {
                System.out.print("\nВведіть значення типу byte: ");
                String byteText = scanner.nextLine();
                byte byteValue = Byte.parseByte(byteText);
                System.out.println("Перетворене значення byte: " + byteValue);

                System.out.print("Введіть значення типу short: ");
                String shortText = scanner.nextLine();
                short shortValue = Short.parseShort(shortText);
                System.out.println("Перетворене значення short: " + shortValue);

                System.out.print("Введіть значення типу int: ");
                String intText = scanner.nextLine();
                int intValue = Integer.parseInt(intText);
                System.out.println("Перетворене значення int: " + intValue);

                System.out.print("Введіть значення типу long: ");
                String longText = scanner.nextLine();
                long longValue = Long.parseLong(longText);
                System.out.println("Перетворене значення long: " + longValue);

                System.out.print("Введіть значення типу float: ");
                String floatText = scanner.nextLine();
                float floatValue = Float.parseFloat(floatText);
                System.out.println("Перетворене значення float: " + floatValue);

                System.out.print("Введіть значення типу double: ");
                String doubleText = scanner.nextLine();
                double doubleValue = Double.parseDouble(doubleText);
                System.out.println("Перетворене значення double: " + doubleValue);

                System.out.print("Введіть значення типу char: ");
                String charText = scanner.nextLine();

                if (charText.length() != 1) {
                    System.out.println("Помилка: потрібно ввести один символ");
                    return;
                }

                char charValue = charText.charAt(0);
                System.out.println("Перетворене значення char: " + charValue);

                System.out.print("Введіть значення типу boolean (true/false): ");
                String booleanText = scanner.nextLine();

                if (!booleanText.equalsIgnoreCase("true") && !booleanText.equalsIgnoreCase("false")) {
                    System.out.println("Помилка: введіть true або false");
                    return;
                }

                boolean booleanValue = Boolean.parseBoolean(booleanText);
                System.out.println("Перетворене значення boolean: " + booleanValue);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введене значення не відповідає потрібному типу");
            }
        }
    }
}