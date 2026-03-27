import java.util.Scanner;

public class InputNumber {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Please Enter Number : ");
                    int number = sc.nextInt();
            while (number != -1) {
                    System.out.print("Please Enter Number : ");
                    number = sc.nextInt();
                }
                
                int sumNum = number + number;
                System.out.print("Please Enter Number : " + sumNum);
            }
        }
    }