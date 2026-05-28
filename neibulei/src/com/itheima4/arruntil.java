package com.itheima4;

public class arruntil {
    private arruntil() {

    }

    public static String array(int[] arr) {
        String s = "[";
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                s += arr[i];
                s += "]";
            } else {

                s += arr[i];
                s += ",";
            }
        }
        return s;
    }

    public static String array2(int[] arr) {
        StringBuilder s = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                s.append(arr[i]);
                s.append("]");
            } else {
                s.append(arr[i]);
                s.append(",");
            }
        }
        return s.toString();
    }

}
