package potds;
import java.util.Scanner;

public class NumberOfGoodPairs {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("Enter length of array: ");
        int n=in.nextInt();
        int[] nums=new int[n];

        System.out.print("Enter array elements: ");
        for(int i=0;i<n;i++){
            nums[i]=in.nextInt();
        }
        System.out.println("Good pairs " + numIdenticalPairs(nums));
    }
    public static int numIdenticalPairs(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
        }
        return count;
    }
}
