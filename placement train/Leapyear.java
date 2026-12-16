import java.util.Scanner;
class Leapyear {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter year");
        int year=sc.nextInt();
        if (year%4==0){
            System.out.println("Leapyear");

        }else{
            System.out.println("not Leapyear");
        }
        sc.close();
    }
}