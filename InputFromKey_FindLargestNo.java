package JavaPrac;

import java.util.Scanner;

public class InputFromKey_FindLargestNo {

    public static void main(String[] args) {

        Scanner Sc= new Scanner(System.in);

        System.out.println("Input Your First Number:");
        int Num1= Sc.nextInt();

        System.out.println("Enter the second Number:");
        int Num2=Sc.nextInt();

        System.out.println("Enter the Third Number:");
        int Num3=Sc.nextInt();
         int largest;

        if (Num1>=Num2 && Num1>=Num3){

            largest=Num1;
        }

        else if (Num2>=Num1 && Num2>=Num3){

            largest=Num2;
        } else {

            largest=Num3;
        }
        System.out.println("The Largest Number is:"+largest);
        Sc.close();
    }
}
