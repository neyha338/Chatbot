import java.util.*;

public class Chatbot {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Bot: Hello!");

        while(true){
            String s=sc.nextLine().toLowerCase();

            if(s.contains("hi")) System.out.println("Bot: Hello Neha!");
            else if(s.contains("java")) System.out.println("Bot: Java is OOP language");
            else if(s.contains("help")) System.out.println("Bot: I am here to help");
            else if(s.contains("bye")) break;
            else System.out.println("Bot: I don't understand");
        }
    }
}