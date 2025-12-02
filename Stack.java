import java.util.Scanner;

public class Stack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int stackSize = 5;
        String[] stack = new String[stackSize];
        int top = -1;

        while (true) {
            System.out.println("\n===== STACK MENU =====");
            System.out.println("1. PUSH");
            System.out.println("2. PEEK");
            System.out.println("3. POP");
            System.out.println("4. EXIT");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    // PUSH operation
                    if (top >= stackSize - 1) {
                        System.out.println("Stack is FULL.");
                    } else {
                        System.out.print("Enter value to push: ");
                        String value = scanner.nextLine();
                        stack[++top] = value;
                        System.out.println(value + " has been pushed onto the stack.");
                    }
                    break;

                case 2:
                    // PEEK operation
                    if (top == -1) {
                        System.out.println("Stack is EMPTY. Nothing to peek.");
                    } else {
                        System.out.println("Top element is: " + stack[top]);
                    }
                    break;

                case 3:
                    // POP operation
                    if (top == -1) {
                        System.out.println("Stack is EMPTY. Nothing to pop.");
                    } else {
                        System.out.println("Popped element: " + stack[top]);
                        stack[top--] = null; // Optional: clear reference
                    }
                    break;

                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
