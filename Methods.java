import java.util.*;
public class Methods 
{
    Scanner sc =new Scanner(System.in);
    void Arithmatic()
    {
        System.out.println("Enter a Number in A:");
        int A=sc.nextInt();
        System.out.println("Enter a Number in B:");
        int B=sc.nextInt();
        System.out.println("Arithmatic Operations are:");
        System.out.println(A + B);      
        System.out.println(A - B);
        System.out.println(A * B);
        System.out.println(A / B);
        System.out.println(A % B);
    }
    void logical()
    {
        System.out.println("Enter a Number in C:");
        int C=sc.nextInt();
        System.out.println("Enter a Number in D:");
        int D=sc.nextInt();
         System.out.println("Enter a Number in E:");
        int E=sc.nextInt();
         System.out.println("Enter a Number in F:");
        int F=sc.nextInt();
        if(C > D && D > E)
        {
            System.out.println("True");
        }
        else if(E > F || F == C)
        {
            System.out.println("Morse code");
        }
        else
        {
            System.out.println("False");
        }
    }
    void Assignment_OP()
    {
        int G=3;
        System.out.println("Assignment operations are:");
        System.out.println(G+=3);
          System.out.println(G-=5);
            System.out.println(G*=2);
              System.out.println(G/=6);
                System.out.println(G%=3);
    }
    void Inc_Dec()
    {
        int X=3;
        int Y=5;
        X= ++X;
        Y= --Y;
        System.out.println("Inc/Dec operations are:");
        System.out.println(X);
        System.out.println(Y);
    }
    void Bitwise()
    {
        int A=7,B=3,C=2,D=0;
        System.out.println("Botwise operations are:");
        System.out.println(A & B);
        System.out.println(A / B);
        System.out.println(C >> D);
        System.out.println(C << D);
        System.out.println(A ^ B);
        System.out.println(~A);
    }
    void Ternary()
    {
        int age=20;
        System.out.println("Ternary operation is:");
        String result =(age>18)?"is +18":"is not +18";
        System.out.println(result);


    }
    public static void main(String[] args) 
    {
        Methods obj=new Methods();
        obj.Arithmatic();
        obj.logical();
        obj.Assignment_OP();
        obj.Inc_Dec();
        obj.Bitwise();
        obj.Ternary();
     }
    
}
