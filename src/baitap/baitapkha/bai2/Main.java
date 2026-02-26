package baitap.baitapkha.bai2;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    static void main() {
        ArrayList<String> list = new ArrayList<>();
        list.add("Paracetamol");
        list.add("Ibuprofen");
        list.add("Panadol");
        list.add("Paracetamol");
        list.add("Aspirin");
        list.add("Ibuprofen");

        ArrayList<String> filterdList = new ArrayList<>();

        for (String element : list) {
            if (!filterdList.contains(element)){
                filterdList.add(element);
            }
        }

        Collections.sort(filterdList);
        System.out.println(filterdList);
    }
}
