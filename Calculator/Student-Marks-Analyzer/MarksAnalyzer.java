import java.util.*;

public class MarksAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        int total = 0;
        for(int i = 1; i <= n; i++){
            System.out.print("Enter marks for subject " + i + ": ");
            total += sc.nextInt();
        }

        double average = (double) total / n;

        System.out.println("\nTotal Marks: " + total);
        System.out.println("Average Marks: " + average);

        if (average >= 90) System.out.println("Grade: A");
        else if (average >= 75) System.out.println("Grade: B");
        else if (average >= 60) System.out.println("Grade: C");
        else System.out.println("Grade: D");

        sc.close();
    }
}
