public class Swap1
{
    public static void main(String[] args){
        int a=51;
        int b=34;
        int temp;
        System.out.println("Before Swapping;");
        System.out.println("Value1:"+a);
        System.out.println("Value2:"+b);
        temp=a;
        a=b;
        b=temp;
        System.out.println("After Swapping;");
        System.out.println("Value1:"+a);
        System.out.println("Value2:"+b);
    }
}