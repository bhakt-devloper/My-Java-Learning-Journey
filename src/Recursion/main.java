package Recursion;

public class main {
    static void print(int n){
        if(n==1) return;
        n--;
        print(n);
        System.out.println(n);
    }
    static void main(String[] args) {
        int n=5;
        print(n);
    }
}
