import java.util.Scanner;

class Main{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int a[]=new int[n];

        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();

        int l=0,r=n-1,lm=0,rm=0,w=0;

        while(l<r){
            if(a[l]<=a[r]){
                if(a[l]>lm)
                    lm=a[l];
                else
                    w+=lm-a[l];
                l++;
            }
            else{
                if(a[r]>rm)
                    rm=a[r];
                else
                    w+=rm-a[r];
                r--;
            }
        }

        System.out.println(w);
    }
}