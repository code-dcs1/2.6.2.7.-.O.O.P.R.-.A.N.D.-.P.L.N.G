import java.util.Scanner;

public class SearchNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] numbers = new int[2][6];
        int count = 0;

        System.out.println("Enter 12 numbers:");
        for (int row = 0; row < numbers.length; row++) {
            for (int col = 0; col < numbers[row].length; col++) {
                numbers[row][col] = input.nextInt();
            }
        }

        System.out.print("Enter a number to search: ");
        int search = input.nextInt();

        for (int row = 0; row < numbers.length; row++) {
            for (int col = 0; col < numbers[row].length; col++) {
                if (numbers[row][col] == search) {
                    count++;
                }
            }
        }

        System.out.println("Occurrence/s: " + count);
        input.close();
    }
}