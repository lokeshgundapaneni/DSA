package MejorityElement;

import java.util.*;
//T.C=o(nlogn)+o(n)
//S.C=0(n)
public class better {
    public static void main(String[] args) {
        int arr[]={1,2,2,2,2,3,2,1,3,4,1,3,2,2,2};
        System.out.println(mejority(arr));
    }
    static int  mejority(int[] arr) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int size= arr.length;
        for (int key : arr) {
            if (mp.containsKey(key)) {
                mp.put(key, mp.get(key) + 1);
            } else {
                mp.put(key, 1);
            }
        }
        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            if (entry.getValue() > size / 2) {
                return entry.getKey();
            }
        }
        return -1;
    }
}
