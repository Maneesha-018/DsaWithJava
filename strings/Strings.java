import java.util.Scanner;

public class Strings {
    public static void main(String [] args){
        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter your name:");
        // String name = sc.nextLine(); 
        // System.out.println("my name is " + name);

        //....functions perform....//

//Concatenation//
        String firstname = "maneesha";
        String lastname = "kumari";
        String fullname = firstname + " " +lastname;
        System.out.println(fullname);

//.length()
        System.out.println(fullname.length());

//CharAt//
        // for(int i=0;i<fullname.length();i++){
        //     System.out.println(fullname.charAt(i));
        // }

//substring// .substring(starting index,ending index(ending index is a non-inclusive))
        // String sentence = "my name is maneesha";
        // String name = sentence.substring(11,sentence.length());
        // System.out.println(name);   
        // System.out.println(sentence.length());   

//String to int//
        String age1 = "18";
        int age2 = Integer.parseInt(age1);  
        System.out.println(age2); 
        
//int to String//        
        int num = 20;
        String nums = String.valueOf(num);
        System.out.println(nums);
    }
    
}
