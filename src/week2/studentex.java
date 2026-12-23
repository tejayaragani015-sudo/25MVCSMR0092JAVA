package week2;

class student{
    int id;
    String name;

    public student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class studentex {
    public static void main(String[] args) {
        student obj = new student(1,"Teja");
        System.out.println(obj.id);
        System.out.println(obj.name);

    }
}
