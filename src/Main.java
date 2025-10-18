import java.util.Scanner;

public class Main {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int b = scanner.nextInt();
        int choice = showMenu();  //выполни метод showMenu() и сохрани то, что он вернет в переменную choice
        operation(choice, a, b);  //вызываем метод operation
    }
    public static int showMenu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Select operation: ");
        System.out.println("1 - Addition");
        System.out.println("2 - Subtraction");
        System.out.println("3 - Multiplication");
        System.out.println("4 - Division");
        int choice = scanner.nextInt();  //вводим то, что хотим выполнить(1, 2, 3, 4)
        clearScreen();
        return choice;  //и возвращаем наше число которое написали
    }
    public static void clearScreen () {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
    public static void operation(int choice, int a, int b) {
        switch (choice) {
            case 1:
                add(a, b);
                break;
            case 2:
                sub(a, b);
                break;
            case 3:
                mul(a, b);
                break;
            case 4:
                div(a, b);
                break;
            default:
                System.out.println("Not correct choice!");
        }
    }
    public static void add(int a, int b) {
        System.out.println(a + " + " + b + " = " + (a + b));
    }
    public static void sub(int a , int b) {
        System.out.println(a + " - " + b + " = " + (a - b));
    }
    public static void mul(int a, int b) {
        System.out.println(a + " * " + b + " = " + (a * b));
    }
    public static void div(int a, int b) {
        if(b != 0) {
            System.out.println(a + " / " + b + " = " + (a / b));
        } else {
            System.out.println("We can't divide by 0!");
        }
    }
}
