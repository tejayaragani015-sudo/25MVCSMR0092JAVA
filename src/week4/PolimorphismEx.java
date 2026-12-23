package week4;

class met{
    int add(int a, int b){
        return a + b;
    }
    int add(int a, int b, int c){
        return a + b + c;
    }
}

public class PolimorphismEx {
    public static void main(String[] args) {

        met obj = new met();
        System.out.println(obj.add(10,20));
        System.out.println(obj.add(10,20,40));
    }
}
/*
"""POLYMORPHISM - 2 types"""

 */