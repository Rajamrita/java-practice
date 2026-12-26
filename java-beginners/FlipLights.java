
public class FlipLights {

    public static int flipLights(int n, int presses) {

        if (presses == 0) {
            return 1;
        }

        if (n == 1) {
            return 2;
        }

        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }

        return presses == 1 ? 4 : (presses == 2 ? 7 : 8);
    }

    public static void main(String[] args) {

        int n = 3;
        int presses = 2;

        System.out.println("Possible Configurations: "
                + flipLights(n, presses));
    }
}
