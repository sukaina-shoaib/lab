public class ArrayOperations {

    public int findMax(int[] arr) {

        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }

    public int findMin(int[] arr) {

        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        return min;
    }

    public static void main(String[] args) {

        ArrayOperations obj = new ArrayOperations();

        int[] data = {12, 5, 45, 7, 20};

        int max = obj.findMax(data);
        int min = obj.findMin(data);

        System.out.println("Maximum Number = " + max);
        System.out.println("Minimum Number = " + min);

        if (max == 45) {
            System.out.println("Max Test Passed");
        } else {
            System.out.println("Max Test Failed");
        }

        if (min == 5) {
            System.out.println("Min Test Passed");
        } else {
            System.out.println("Min Test Failed");
        }
    }
}