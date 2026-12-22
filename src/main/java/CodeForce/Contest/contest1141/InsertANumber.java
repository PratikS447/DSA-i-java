package CodeForce.Contest.contest1141;

import java.util.Scanner;

public class InsertANumber {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int x = sc.nextInt();

            int arr[] = new int[n];
            for(int i = 0; i < n; i++){
                arr[i] = sc.nextInt();
            }

            long tempStart = x;
            long costStart = x;

            long tempEnd = arr[0];
            long costEnd = arr[0];

            StringBuilder sb = new StringBuilder();
            for(int i = 0; i < n; i++){
                tempStart = Math.max(arr[i], tempStart);
                costStart += tempStart;

                tempEnd = Math.max(arr[i], tempEnd);
                costEnd += tempEnd;

                sb.append(Math.max(costStart, costEnd)).append(" ");
            }

            System.out.println(sb);
        }
    }
}
