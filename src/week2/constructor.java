package week2;

class baby{
    String name;

    baby(String name){
        this.name = name;
    }
}

public class constructor {
    public static void main(String[] args) {
        baby obj = new baby("Ammu");
        System.out.println(obj.name);
    }
}
