package baitap.baitapgioi.bai3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static <T> List<T> findCommonPatients(List<T> listA, List<T> listB) {
        List<T> result = new ArrayList<>();

        for (T item : listA) {
            if (listB.contains(item) && !result.contains(item)) {
                result.add(item);
            }
        }

        return result;
    }

    static void main() {
        List<Integer> khoaNoi_ID = Arrays.asList(101, 102, 105);
        List<Integer> khoaNgoai_ID = Arrays.asList(102, 105, 108);

        List<Integer> commonID = findCommonPatients(khoaNoi_ID, khoaNgoai_ID);
        System.out.println("Test Case 1 Output: " + commonID);

        List<String> khoaNoi_BHYT = Arrays.asList("DN01", "DN02", "DN03");
        List<String> khoaNgoai_BHYT = Arrays.asList("DN02", "DN04");

        List<String> commonBHYT = findCommonPatients(khoaNoi_BHYT, khoaNgoai_BHYT);
        System.out.println("Test Case 2 Output: " + commonBHYT);
    }
}
