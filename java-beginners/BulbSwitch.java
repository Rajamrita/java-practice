
public class BulbSwitch {

    public static int bulbSwitch(int n) {

        return (int) Math.sqrt(n);
    }

    public static void main(String[] args) {

        int n = 10;

        System.out.println("Bulbs ON: " + bulbSwitch(n));
    }
}
