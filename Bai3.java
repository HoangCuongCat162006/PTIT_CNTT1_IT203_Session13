package Session13;

import java.util.ArrayList;
import java.util.List;

public class Bai3 {

    // Tìm các bệnh nhân xuất hiện ở cả 2 danh sách
    public static <T> List<T> findCommonPatients(List<T> a, List<T> b) {
        ArrayList<T> common = new ArrayList<T>();

        for (int i = 0; i < a.size(); i++) {
            T x = a.get(i);

            if (b.contains(x) && !common.contains(x)) {
                common.add(x);
            }
        }

        return common;
    }

    public static void main(String[] args) {
        // Test case 1: Integer
        ArrayList<Integer> listA1 = new ArrayList<Integer>();
        listA1.add(101);
        listA1.add(102);
        listA1.add(105);

        ArrayList<Integer> listB1 = new ArrayList<Integer>();
        listB1.add(102);
        listB1.add(105);
        listB1.add(108);

        List<Integer> result1 = findCommonPatients(listA1, listB1);
        System.out.println("Test Case 1 Output: " + result1);

        // Test case 2: String
        ArrayList<String> listA2 = new ArrayList<String>();
        listA2.add("DN01");
        listA2.add("DN02");
        listA2.add("DN03");

        ArrayList<String> listB2 = new ArrayList<String>();
        listB2.add("DN02");
        listB2.add("DN04");

        List<String> result2 = findCommonPatients(listA2, listB2);
        System.out.println("Test Case 2 Output: " + result2);
    }
}