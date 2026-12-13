import java.util.Arrays;

class capacity {

    static String[] growQueue(String current[], int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("Capacity too small");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        String current[] = {"Event1", "Event2", "Event3"};

        String result[] = growQueue(current, 5);

        System.out.println(Arrays.toString(result));
    }
}