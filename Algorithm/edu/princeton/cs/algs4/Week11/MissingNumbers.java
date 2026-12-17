package Week11;

import java.util.*;

public class MissingNumbers {

    // Cách 1: Bảng băm, sau đó sắp xếp
    // Thời gian trung bình: O(n + m + d log d)
    public static List<Integer> missingByHash(List<Integer> arr, List<Integer> brr) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : brr) count.merge(x, 1, Integer::sum);
        for (int x : arr) count.merge(x, -1, Integer::sum);

        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            if (e.getValue() > 0) result.add(e.getKey());
        }
        Collections.sort(result);
        return result;
    }

    // Cách 2: Chỉ dùng sắp xếp và hai con trỏ
    // Thời gian: O(n log n + m log m)
    public static List<Integer> missingBySorting(List<Integer> arr, List<Integer> brr) {
        List<Integer> a = new ArrayList<>(arr);
        List<Integer> b = new ArrayList<>(brr);
        Collections.sort(a);
        Collections.sort(b);

        List<Integer> result = new ArrayList<>();
        int i = 0;
        for (int x : b) {
            while (i < a.size() && a.get(i) < x) i++;

            if (i < a.size() && a.get(i) == x) {
                i++;
            } else if (result.isEmpty() || result.get(result.size() - 1) != x) {
                result.add(x);
            }
        }
        return result;
    }

    // Cách 3: Sắp xếp đếm (Counting Sort)
    // Thời gian: O(n + m), bộ nhớ phụ: O(1)
    public static List<Integer> missingByCounting(List<Integer> arr, List<Integer> brr) {
        int min = Collections.min(brr);
        int[] count = new int[101];

        for (int x : brr) count[x - min]++;
        for (int x : arr) count[x - min]--;   // giả thiết mọi số của A đều có trong B

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i <= 100; i++) {
            if (count[i] > 0) result.add(i + min);
        }
        return result;
    }

    private static List<Integer> readList(Scanner sc) {
        int size = sc.nextInt();
        List<Integer> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) list.add(sc.nextInt());
        return list;
    }

    private static void print(String name, List<Integer> list) {
        System.out.print(name + ":");
        for (int x : list) System.out.print(" " + x);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> arr = readList(sc);
        List<Integer> brr = readList(sc);

        print("Cach 1", missingByHash(arr, brr));
        print("Cach 2", missingBySorting(arr, brr));
        print("Cach 3", missingByCounting(arr, brr));
        sc.close();
    }
}