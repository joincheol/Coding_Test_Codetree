import java.util.Scanner;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        LinkedList<Integer> numbers = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            String command = sc.next();
            // Please write your code here.
            if(command.equals("push_front")){
                int front = sc.nextInt();
                numbers.addFirst(front);
            }
            else if(command.equals("push_back")){
                int back = sc.nextInt();
                numbers.addLast(back);
            }
            else if(command.equals("pop_front")){
                System.out.println(numbers.pollFirst());
            }
            else if(command.equals("pop_back")){
                System.out.println(numbers.pollLast());
            }
            else if(command.equals("size")){
                System.out.println(numbers.size());
            }
            else if(command.equals("empty")){
                if(numbers.isEmpty()){
                    System.out.println(1);
                }
                else{
                    System.out.println(0);
                }
            }
            else if(command.equals("front")){
                System.out.println(numbers.peekFirst());
            }
            else if(command.equals("back")){
                System.out.println(numbers.peekLast());
            }
        }
    }
}