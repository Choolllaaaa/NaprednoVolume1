//package MojDDVTest;
//import java.util.*;
//import java.io.*;
//
//class AmountNotAllowedException extends Exception{
//    public AmountNotAllowedException(int amount){
//        System.out.println("Receipt with amount " + amount + " is not allowed to be scanned");
//    }
//}
//
//class MojDDV{
//
//    public MojDDV(){}
//
//    void readRecords (InputStream inputStream) throws IOException, AmountNotAllowedException {
//        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
//        Integer id = Integer.parseInt(reader.readLine());
//
//        reader.lines()
//                .filter(Objects::nonNull)
//                .map((a,b) -> {
//                    if ()
//                })
//    }
//    void printTaxReturns (OutputStream outputStream){
//
//    }
//}
//
//public class MojDDVTest {
//
//    public static void main(String[] args) throws IOException, AmountNotAllowedException {
//
//        MojDDV mojDDV = new MojDDV();
//
//        System.out.println("===READING RECORDS FROM INPUT STREAM===");
//        mojDDV.readRecords(System.in);
//
//        System.out.println("===PRINTING TAX RETURNS RECORDS TO OUTPUT STREAM ===");
//        mojDDV.printTaxReturns(System.out);
//
//    }
//}