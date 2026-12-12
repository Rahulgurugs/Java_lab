
import java.util.Scanner;

public class MarksDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s1 = sc.next();
        String s2 = sc.next();
        String s3 = sc.next();

        Integer m1 = Integer.valueOf(s1);
        Integer m2 = Integer.valueOf(s2);
        Integer m3 = Integer.valueOf(s3);

        Integer total = m1 + m2 + m3;

        double average = total / 3.0;

        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);

        sc.close();
    }
}
