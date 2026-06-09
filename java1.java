import java.util.*;

class java1{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter a=");
int a=sc.nextInt();
System.out.println("Enter b=");
int b=sc.nextInt();
System.out.println("Enter c=");
int c=sc.nextInt();

//odd or even

if(a % 2==0){
    System.out.println(a + " is even");
}
else{
  System.out.println(a + " is odd");
}

//pos or neg

if(a >=0){
  System.out.println(a + " is positive");
}
else{
 System.out.println(a + " is negative");
}

//large of 2

if(a > b){
System.out.println(a + " is greater");
}
else{
 System.out.println(b + " is greater"); 
}

//large of 3

if(a > b && a > c){
 System.out.println(a + " is greater");
}
else if(b > a && b>c){
 System.out.println(b + " is greater");
}
else{
 System.out.println(c + " is greater");
}

//multiple

for(int i=0;i<10;i++){
 System.out.println(a + "*" + i +  "=" + a*i);
}

//1 to 10
for(int i=0;i<=10;i++){
System.out.print(i + " ");
}

//10 to 1
for(int i=10;i>=1;i++){
System.out.print(i + " ");
}
//sum of n 
int sum=0;
for(int i=1;i<a;i++){
 sum=sum+i;
}
System.out.println(sum);

// fact

int fact=1;
for(int i=1;i<=a;i++){
 fact=fact*i;
}
System.out.println(fact);

// count
int num=sc.nextInt();
int count=0;
while(num>0){
 num=num/10
 count++;
}
System.out.println(count);
}
//rev
int num = sc.nextInt();
int temp=num;
int rev=0;
int dig;
while(num>0){
 dig=num % 10;
 rev= rev * 10 + dig;
 num = num / 10;
}
System.out.println(rev);
if(temp == rev)
{
 System.out.println("NUM IS PALINDROME");
}
else{
 System.out.println("NUM IS NOT PALINDROME");
}

// sum of digit
int num= sc.nextInt();
int sum=0;
while(num > 0){
int dig= num % 10;
sum=sum+num;
num= num/10;
}
System.out.println(sum);

// fibo
int n=sc.nextInt();
int f=0;
int s=1;
System.out.println(f);
System.out.println(s);
int t;
for(int i=0;i<=n;i++){
   t=f+s;
  System.out.println(t);
  f=s;
 s=t;
}


}