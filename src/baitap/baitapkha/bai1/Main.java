package baitap.baitapkha.bai1;

import java.util.ArrayList;
import java.util.Iterator;

public class Main {
    static void main() {
        ArrayList<Double> array = new ArrayList<>();
        array.add(36.5);
        array.add(40.2);
        array.add(37.0);
        array.add(12.5);
        array.add(39.8);
        array.add(99.9);
        array.add(36.8);

        System.out.println("Danh sách ban đầu: " + array);

        Iterator<Double> iterator = array.iterator();

        while (iterator.hasNext()) {
            Double element = iterator.next();

            if (element < 34.0 || element > 42.0) {
                iterator.remove();
            }
        }

        System.out.println("Danh sách sau khi lọc: " + array);

        double total = 0.0;
        for (Double number : array) {
            total += number;
        }

        System.out.println("Nhiệt độ trung bình: " + total / array.size());
    }
}
