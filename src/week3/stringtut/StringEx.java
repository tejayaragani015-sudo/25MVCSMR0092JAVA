package week3.stringtut;
class Teja{
    String T = "Ammu";
}
class Varun{}
public class StringEx {
    public static void main(String[] args) {

        String a = new String("Sai");
        /*s=s.concat(" kumar");
        System.out.println(s);
         */

        String b = new String("Sai");
        System.out.println(a == b);
        System.out.println(a.equals(b));
    }
}


        /*String a = new String("Sai");

        System.out.println(s == a);
    }
}

         */
/*

String is Immutable, it creates new object
2 ways to create object

1)String Literal
2)New keyword

== checks Address reference
.equals checks content value

 */