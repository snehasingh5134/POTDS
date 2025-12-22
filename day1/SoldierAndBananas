package potds;
import java.util.Scanner;

public class SoldierAndBananas {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("Cost of 1st banana k:");
        int k=in.nextInt();

        System.out.println("Enter Initial number of dollars the soldier has n:");
        int n=in.nextInt();

        System.out.println("number of bananas he wants w:");
        int w=in.nextInt();

        System.out.println("Dollars does he have to borrow from his friend soldier to buy w bananas " + DollarBorrowNeed(k,n,w));
    }

    public static int DollarBorrowNeed(int k,int n,int w){
        int sum=0;
        int s =0;
        for(int i=1;i<=w;i++){
            sum+=i*k;
            if(sum>n){
                s=sum-n;
            }
        }
        return s;
    }
}

