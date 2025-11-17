package RMI;

import java.util.*;
import java.rmi.*;
import java.rmi.registry.*;

public class to_hop_ke_tiep {
    private static String nextPermutation(String s) {
        String[] parts = s.trim().split("[,\\s]+");
        int n = parts.length;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(parts[i]);
        }
        int i = n - 2;
        while (i >= 0 && a[i] >= a[i + 1])  i--;
        if (i >= 0) {
            int j = n - 1;
            while (j >= 0 && a[j] <= a[i])  j--;
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
            int l = i + 1, r = n - 1;
            while (l < r) {
                tmp = a[l];
                a[l] = a[r];
                a[r] = tmp;
                l++;
                r--;
            }
        } else   Arrays.sort(a);
        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < n; k++) {
            if (k > 0) sb.append(",");
            sb.append(a[k]);
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        Registry rg = LocateRegistry.getRegistry("203.162.10.109", 1099);
        DataService ds = (DataService) rg.lookup("RMIDataService");

        String ma = "B22DCCN804";
        String code = "RYh3zVZb";

        // a. Gọi requestData để nhận dữ liệu
        Object res = ds.requestData(ma, code);
        String input = (String) res;
        System.out.println("Du lieu nhan duoc: " + input);

        // b. Tính tổ hợp (hoán vị) kế tiếp
        String next = nextPermutation(input);
        System.out.println("To hop ke tiep: " + next);

        // c. Gửi kết quả về server
        ds.submitData(ma, code, next);

        // d. Kết thúc chương trình
        System.out.println("Da gui ket qua ve server. Ket thuc client.");
    }
}
