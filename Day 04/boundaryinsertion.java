import java.util.Arrays;

class boundaryinsertion {

    static int findOrInsertionSlot(long timestamps[],
                                   int fromIndex,
                                   int toIndex,
                                   long targetKey) {

        int result = Arrays.binarySearch(
            timestamps, fromIndex, toIndex, targetKey
        );

        if (result >= 0) {
            return result;
        }

        return -result - 1;
    }

    public static void main(String[] args) {

        long timestamps[] = {10, 20, 30, 40, 50, 60};

        System.out.println(
            findOrInsertionSlot(timestamps, 1, 5, 35)
        );
    }
}