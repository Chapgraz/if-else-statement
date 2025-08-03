import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Mathematics Score: ");
        int math = input.nextInt();

        System.out.println("English Score: ");
        int english = input.nextInt();

        System.out.println("Science Score: ");
        int science = input.nextInt();

        System.out.println("Computer Score: ");
        int computer = input.nextInt();

        System.out.println("History Score: ");
        int history = input.nextInt();

        int total = math + english + science + computer + history;
        int overall = (total * 100) / 500;

        System.out.println("Overall Percentage: " + overall + "%");

        if (overall >= 90 && overall <= 100) {
            System.out.println("Grade: A");
        } else if (overall >= 85 && overall <= 89) {
            System.out.println("Grade: B");
        } else if (overall >= 80 && overall <= 84) {
            System.out.println("Grade: C");
        } else if (overall >= 75 && overall <= 79) {
            System.out.println("Grade: D");
        } else if (overall >= 70 && overall <= 74) {
            System.out.println("Grade: F");
        } else {
            System.out.println("Invalid Input or Failed");
        }

        input.close();
    }
}
