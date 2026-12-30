public class ArrayUtility {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};

        print(nums);
        System.out.println("Sum: " + sum(nums));
        System.out.println("Average: " + average(nums));
    }

    // 1. Prints elements separated by ", " on a single line
    public static void print(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // 2. Returns the sum of all elements
    public static int sum(int[] array) {
        int total = 0;
        for (int num : array) {
            total += num;
        }
        return total;
    }

    // 3. Returns the average to two decimal places (truncated, without Math)
    public static double average(int[] array) {
        if (array.length == 0) {
            return 0.0;
        }
        long hundredths = (long) sum(array) * 100 / array.length;
        return hundredths / 100.0;
    }

    // 4. Returns the minimum value in the array
    public static int minimum(int[] array) {
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }

    // 5. Returns the maximum value in the array
    public static int maximum(int[] array) {
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    // 6. Counts even numbers using an enhanced for loop
    public static int evenCount(int[] array) {
        int count = 0;
        for (int num : array) {
            if (num % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    // 7. Returns a new reversed copy of the array
    public static int[] reverseOne(int[] array) {
        int[] reversed = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            reversed[i] = array[array.length - 1 - i];
        }
        return reversed;
    }

    // 8. Reverses the array in-place
    public static void reverseTwo(int[] array) {
        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
    }

    // 9. Checks if a target int exists in the array
    public static boolean linearSearchInt(int[] array, int target) {
        for (int num : array) {
            if (num == target) {
                return true;
            }
        }
        return false;
    }

    // 10. Checks if a target String exists in the array
    public static boolean linearSearchString(String[] array, String target) {
        for (String str : array) {
            if (str != null && str.equals(target)) {
                return true;
            }
        }
        return false;
    }

    // 11. Multiplies each element by 2 in-place
    public static void multiplyByTwo(int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] *= 2;
        }
    }

    // 12. Multiplies each element by n in-place
    public static void multiplyByN(int[] array, int n) {
        for (int i = 0; i < array.length; i++) {
            array[i] *= n;
        }
    }

    // 13. Returns elements joined as a string (format the tester expects: "1, 2, 3")
    public static String toString(int[] array) {
        String result = "";
        for (int i = 0; i < array.length; i++) {
            result += array[i];
            if (i < array.length - 1) {
                result += ", ";
            }
        }
        return result;
    }

    // 14. Checks if any two distinct elements sum to target
    public static boolean twoSum(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == target) {
                    return true;
                }
            }
        }
        return false;
    }

    // 15. Shifts all elements one position to the right
    public static void shiftRight(int[] array) {
        if (array.length <= 1) {
            return;
        }
        int last = array[array.length - 1];
        for (int i = array.length - 1; i > 0; i--) {
            array[i] = array[i - 1];
        }
        array[0] = last;
    }

    // 16. Shifts all elements one position to the left
    public static void shiftLeft(int[] array) {
        if (array.length <= 1) {
            return;
        }
        int first = array[0];
        for (int i = 0; i < array.length - 1; i++) {
            array[i] = array[i + 1];
        }
        array[array.length - 1] = first;
    }

    // 17. Shifts all elements n positions to the right
    public static void shiftRightNTimes(int[] array, int n) {
        if (array.length <= 1) {
            return;
        }
        int shifts = n % array.length;
        for (int i = 0; i < shifts; i++) {
            shiftRight(array);
        }
    }

    // 18. Shifts all elements n positions to the left
    public static void shiftLeftNTimes(int[] array, int n) {
        if (array.length <= 1) {
            return;
        }
        int shifts = n % array.length;
        for (int i = 0; i < shifts; i++) {
            shiftLeft(array);
        }
    }
}