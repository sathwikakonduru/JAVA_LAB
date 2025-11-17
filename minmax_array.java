import java.util.Scanner;
class minmax_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), arr[] = new int[n], min, max;
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        min = max = arr[0];
        for(int i=1;i<n;i++){ if(arr[i]<min) min=arr[i]; if(arr[i]>max) max=arr[i]; }
        System.out.println("Smallest: "+min+"\nLargest: "+max);
    }
}
