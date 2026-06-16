//this is my code
public class CountA {

    public int countA(String str) {

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == 'A' || str.charAt(i) == 'a') {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        CountA obj = new CountA();

        int result = obj.countA("ApplAication");

        System.out.println("Number of A's = " + result);

        if (result == 3) {
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
        }
    }
}
