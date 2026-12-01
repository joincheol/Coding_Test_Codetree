import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        ArrayList<Integer> array = new ArrayList<>();

        for(int i=0; i<n; i++){
            String order = sc.next();
            
            if(order.equals("push_back")){
                int num = sc.nextInt();
                array.add(num);
            }
            else if(order.equals("pop_back")){
                array.remove(array.size() - 1);
            }
            else if(order.equals("size")){
                System.out.println(array.size());
            }
            else if(order.equals("get")){
                int idx = sc.nextInt();
                System.out.println(array.get(idx-1));
            }
        }
    }
}