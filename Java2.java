import java.util.*;
class java2{

public void sumofarray(int n, int[] arr
){
 int sum=0;
 for(int i=0;i<n;i++){
   sum=sum+arr[i];
}
System.out.println("SUM OF ARRAY= " + sum);
}

public void maxofarray(int n,int[] arr){
int max=arr[0];
for(int i=0;i<n;i++){
 if(arr[i] > max){
    max=arr[i];
}
}
System.out.println("MAX OF ARRAY= " + max);
}

public void minofarray(int n,int[] arr){
int min=arr[0];
for(int i=0;i<n;i++){
 if(arr[i] < min){
    min=arr[i];
}
}
System.out.println("MIN OF ARRAY= " + min);
}

public void evenoddarray(int n,int[] arr){
 int ce=0;
 int co=0;
 for(int i=0;i<n;i++){
   if(arr[i] % 2 == 0){
       ce++;
}
  else{
    co++;
}
}
System.out.println("EVEN COUNT= " + ce);
System.out.println("ODD COUNT= " + co);

}
public void reversearray(int n,int[] arr){
 int s=0;
 int e=n-1;
 while(s < e){
   int t=arr[s];
   arr[s]=arr[e];
   arr[e]=t;
   s++;
   e--;

}
System.out.println("REVERSE THE ARRAY:");
for(int i=0;i<n;i++){
System.out.print(arr[i] + " ");
}
}

public void search(int n,int[] arr){

    System.out.println("\nEnter search element:");
    Scanner sc1 = new Scanner(System.in);

    int x = sc1.nextInt();

    int res = linsrc(n,x,arr);
   

    if(res == -1){
        System.out.println("SEARCH ELEMENT NOT FOUND");
    }
    else{
        System.out.println("ELEMENT FOUND AT POSITION : " + res);
    }
}

public int linsrc(int n,int x,int[] arr){

    for(int i=0;i<n;i++){

        if(arr[i] == x){
            return i + 1;
        }
    }

    return -1;
}

public void bubblesort(int n,int[] arr){
 for(int i=0i<ni++)
      for(int j=0;j<n-i-1;j++)
            if(arr[j]>arr[j+1])
                         arr[j],arr[j+1]=arr[j+1],arr[j];
System.out.println("SORTED ARRAY:");
for(int i=0i<n;i++)
   System.out.print(arr[i]);
 
 
}

public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter size of an array:");
int n=sc.nextInt();
int arr[]=new int[n];
System.out.println("Enter elements of an array:");
for(int i=0;i<n;i++){
 arr[i]=sc.nextInt();
}
java2 s=new java2();
s.sumofarray(n,arr);
s.maxofarray(n,arr);
s.minofarray(n,arr);
s.evenoddarray(n,arr);
s.reversearray(n,arr);
s.search(n,arr);
s.bubblesort(n,arr);

}
}