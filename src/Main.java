//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Задание 1
        int[] inputArray1 = {1000, 2356, 1150, 5038, 3578};
        float[] outputArray1 = new float [4];
        int sum = 0;
        int min = inputArray1[0];
        int max = inputArray1[0];
        for (int element : inputArray1) {
            sum = sum + element;
            if (min > element) {
                min = element;
            }
            if (max < element) {
                max = element;
            }
        }
        float sred = (float) sum / inputArray1.length;
        outputArray1[0] = sum;
        outputArray1[1] = max;
        outputArray1[2] = min;
        outputArray1[3] = sred;
        for (int element : inputArray1) {
            System.out.println(element);
        }
        for (float element : outputArray1) {
            System.out.println(element);
        }

        // Задание 2
        int[] inputArray2 = {12567, 34583, 23954, 16548, 34512};
        float[] outputArray2 = new float[5];
        int index = 0;
        for (int element : inputArray2) {
            outputArray2[index] = (float) element / 100 * 13;
            index++;
        }
        for (int element : inputArray2) {
            System.out.println(element);
        }
        for (float element : outputArray2) {
            System.out.println(element);
        }

        // Задание 3
        int[] inputArray3 = {6000, 3000, 4000, 7000, 2000};
        boolean[] outputArray3 = new boolean[5];
        index = 0;
        for (int element : inputArray3) {
            if (element > 5000) {
                outputArray3[index] = true;
            } else {
                outputArray3[index] = false;
            }
            index++;
        }
        for (int element : inputArray3) {
            System.out.println(element);
        }
        for (boolean element : outputArray3) {
            System.out.println(element);
        }

        // Задание 4
        int[] inputArray4 = {1000, -2000, -2000, 3000, -4000};
        boolean[] outputArray4 = {true};
        for (int element : inputArray4) {
            if (element < 0) {
                outputArray4[0] = false;
                break;
            }
        }
        for (int element : inputArray4) {
            System.out.println(element);
        }
        for (boolean element : outputArray4) {
            System.out.println(element);
        }

        // Задание 5
        int[] inputArray5 = {10000, -3000, 0, 2000, 5000};
        int[] outputArray5 ={0};
        for (int element : inputArray5) {
            if (element > 0) {
                outputArray5[0]++;
            }
        }
        for (int element : inputArray5) {
            System.out.println(element);
        }
        for (int element : outputArray5) {
            System.out.println(element);
        }


    }
}