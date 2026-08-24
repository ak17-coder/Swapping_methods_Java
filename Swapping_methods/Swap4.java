public class Swap4
{
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        System.out.println("Before Swapping;");
        System.out.println("Value1:"+a);
        System.out.println("Value2:"+b);
        a = a*b;
        b = a/b;
        a = a/b;
        System.out.println("Before Swapping;");
        System.out.println("Value1:"+a);
        System.out.println("Value2:"+b);
    }
}
