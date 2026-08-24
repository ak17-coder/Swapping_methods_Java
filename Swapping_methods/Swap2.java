public class Swap2 {
    public static void main(String[] args){
        int a=45;
        int b=32;
        System.out.println("Before Swapping;");
        System.out.println("Value1:"+a);
        System.out.println("Value2:"+b);
        a = a+b;//45+32=77
        b = a-b;//77-32=45
        a = a-b;//77-45=32
        System.out.println("After Swapping;");
        System.out.println("Value1:"+a);
        System.out.println("Value2:"+b);
    }
}
