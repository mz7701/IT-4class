import java.util.Arrays;

public class v1 {
    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 5};

        for(int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        System.out.println(Arrays.toString(numbers));
        System.out.println(numbers.length);
        System.out.println(numbers[0]);

        System.out.println(numbers[2+numbers.length-3]);



        System.out.println("hello world");

    }
}