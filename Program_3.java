import java.util.Scanner;

class Student {
    String usn, name, branch;
    long phone;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] s = new Student[n];

        for (int i = 0; i < n; i++) {

            s[i] = new Student();

            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Enter USN: ");
            s[i].usn = sc.next();

            System.out.print("Enter Name: ");
            s[i].name = sc.next();

            System.out.print("Enter Branch: ");
            s[i].branch = sc.next();

            System.out.print("Enter Phone: ");
            s[i].phone = sc.nextLong();
        }

        System.out.println("\n--- Student Details ---");

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.println("USN    : " + s[i].usn);
            System.out.println("Name   : " + s[i].name);
            System.out.println("Branch : " + s[i].branch);
            System.out.println("Phone  : " + s[i].phone);
        }

        sc.close();
    }
}


OUTPUT:
Enter number of students: 2

Enter details of Student 1
Enter USN: 4JI23CS001
Enter Name: Rahul
Enter Branch: CSE
Enter Phone: 9876543210

Enter details of Student 2
Enter USN: 4JI23CS002
Enter Name: Anu
Enter Branch: CSE
Enter Phone: 9876543211

--- Student Details ---

Student 1
USN    : 4JI23CS001
Name   : Rahul
Branch : CSE
Phone  : 9876543210

Student 2
USN    : 4JI23CS002
Name   : Anu
Branch : CSE
Phone  : 9876543211
