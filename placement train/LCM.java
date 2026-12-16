
public class LCM {
    public static void main(String[] args) {

        int a = 5;           
        int b = 10;
        int lcm = a;

        while (lcm % b != 0) {
            lcm++;
        }

        System.out.println("LCM = " + lcm);
    }
}
