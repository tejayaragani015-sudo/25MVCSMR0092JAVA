package week1;

class cricket{
    int overs;

    void bowling(){
        System.out.println("Bhumrah is bowling");
    }
}

public class cricketexample {
    public static void main(String[] args) {
        cricket obj = new cricket();
        obj.overs  = 50;
        obj.bowling();
    }
}
