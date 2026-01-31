package MatrixSum;
import java.util.Arrays;
import java.util.Scanner;

public class MatrixSum {
    public static void main(String[] args) {

    }
    public static double sum(double[][] a){
        double sum =0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                sum += a[i][j];
            }
        }
        return sum;
    }
    public static double average(double[][] a){
        double sum = sum(a);
        int len = a.length * a[0].length;
        return  sum / len;
    }
    //So Streams-------------------------------------------------

    public static double sumStream(double[][] a){
        return Arrays.stream(a).mapToDouble(row -> Arrays.stream(row).sum()).sum();
    }

}

