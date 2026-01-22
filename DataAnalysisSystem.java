import java.util.Scanner;
public class DataAnalysisSystem {

    static Scanner scanner = new Scanner(System.in);

    // ANSI Colors for console formatting
    public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[36m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String YELLOW = "\u001B[33m";

    public static void main(String[] args) {
        System.out.println(CYAN + "=== DATA ANALYSIS & ARRAY SYSTEM ===" + RESET);
        
        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput();

            switch (choice) {
                case 1:
                    analyzeOneDimensionalData();
                    break;
                case 2:
                    demonstrateMultiDimensionalArray();
                    break;
                case 3:
                    triggerExceptionDemo();
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting System. Goodbye!");
                    break;
                default:
                    System.out.println(RED + "Invalid option." + RESET);
            }
        }
        scanner.close();
    }

    public static void analyzeOneDimensionalData() {
        System.out.print("\nHow many numbers do you want to analyze? ");
        int size = getIntInput();
    
        int[] data = new int[size];

        System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Data [" + i + "]: ");
            data[i] = getIntInput();
        }

        int sum = 0;
        int max = data[0];
        int min = data[0];

        for (int num : data) {
            sum += num;
            if (num > max) max = num;
            if (num < min) min = num;
        }
        double avg = (double) sum / size;

        System.out.println(GREEN + "\n--- STATISTICAL REPORT ---" + RESET);
        System.out.println("Sum     : " + sum);
        System.out.printf("Average : %.2f\n", avg);
        System.out.println("Max     : " + max);
        System.out.println("Min     : " + min);

        System.out.println("\nOriginal Data: " + arrayToString(data));
        performBubbleSort(data);
        System.out.println("Sorted Data  : " + arrayToString(data));
    }

 
    public static void performBubbleSort(int[] arr) {
        int n = arr.length;
 
        for (int i = 0; i < n - 1; i++) {
  
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }



    public static void demonstrateMultiDimensionalArray() {
        System.out.println(YELLOW + "\n--- 2D ARRAY DEMO (Matrix) ---" + RESET);

        int[][] matrix = {
            {85, 90}, 
            {70, 60}, 
            {95, 100} 
        };

        System.out.println("Student Marks Matrix (Rows=Students, Cols=Subjects):");

        for (int i = 0; i < matrix.length; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print("[" + matrix[i][j] + "] ");
            }
            System.out.println(); 
        }
    }


    public static void triggerExceptionDemo() {
        System.out.println(RED + "\n--- EXCEPTION HANDLING DEMO ---" + RESET);
        int[] demoArr = {10, 20, 30};
        System.out.println("Array has 3 elements. Indices are 0, 1, 2.");
        System.out.print("Enter an index to access: ");
        int index = getIntInput();

        try {

            System.out.println("Value at index " + index + ": " + demoArr[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(RED + "ERROR: You tried to access an index that doesn't exist!" + RESET);
            System.out.println("System message: " + e.getMessage());
        }
    }


    public static void printMenu() {
        System.out.println("\n1. Analyze Numbers (1D Array + Sort)");
        System.out.println("2. Show Matrix (2D Array)");
        System.out.println("3. Test Error Handling");
        System.out.println("4. Exit");
        System.out.print("Select Option: ");
    }

    public static String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder("[ ");
        for (int i : arr) {
            sb.append(i).append(" ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next();
        }
        return scanner.nextInt();
    }
}