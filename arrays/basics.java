package arrays;
import java.util.Scanner;

public class basics {

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int size = sc.nextInt(); //initianlize size by taking input
        
        // int [] subjectMarks = new int [size];
        // // subjectMarks[0] = 95; 
        // // subjectMarks[1] = 96;
        // // subjectMarks[2] = 94; //stored value of first 3 index

        // for(int i=0;i<subjectMarks.length;i++){
        //     subjectMarks[i] = sc.nextInt();  
        // } // storing values by taking input

        // // System.out.println(subjectMarks[0]);

        // for(int i=0;i<subjectMarks.length;i++){
        //     System.out.println(subjectMarks[i]);
        // }



        //PROBLEM {search x no. and print index no. of x}//
        Scanner sc = new Scanner (System.in);
        System.out.println("enter the size of array");
        int size = sc.nextInt();
        int [] number = new int[size]; 
        
        System.out.println("enter the value of elements");
        for(int i=0;i<number.length;i++){
            number[i] = sc.nextInt();
        }

        System.out.println("enter the value of x:");
        int x = sc.nextInt();

        for(int i=0;i<number.length;i++){
            if(number[i]==x){
                System.out.print("X value is stored at index no.");
                System.out.println(i);
            }
        }

    }
}