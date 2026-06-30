import java.util.Scanner;
import java.util.Arrays;
 class Second_max {

    public static void main(String[] args) {
        int[] marks = new int[5];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter the num: ");
            marks[i] = sc.nextInt();
        }

        int max = marks[0];
        int secondMax = marks[0];

        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > max) {
                secondMax = max;
                max = marks[i];
            } else if (marks[i] > secondMax && marks[i] != max) {
                secondMax = marks[i];
            }
        }

        System.out.println("Second Maximum Value: " + secondMax);

        sc.close();
    }
}