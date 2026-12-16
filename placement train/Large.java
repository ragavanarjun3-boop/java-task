import java.util.Scanner;

class Large{
    public static void main(String[] args) {
        int a, b, c;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three numbers: ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        if (a >= b && a >= c)
            System.out.println(a + " is Large");
        else if (b >= a && b >= c)
            System.out.println(b + " is  Large");
        else
            System.out.println(c + " is  Large");
    }
}