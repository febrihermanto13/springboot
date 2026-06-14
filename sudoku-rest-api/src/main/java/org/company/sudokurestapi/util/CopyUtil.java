package org.company.sudokurestapi.util;

public class CopyUtil {
    public static int[][] copy(int[][] source) {

        int[][] result = new int[source.length][source[0].length];

        for (int i = 0; i < source.length; i++) {
            System.arraycopy(source[i], 0, result[i], 0, source[i].length);
        }

        return result;
    }
}
