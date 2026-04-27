public class Test {
    int a=10;
    int b=20;
    static  int c=30;
    static int d=40;
    void m1()
    {
        System.out.println(a);
        System.out.println(b);
        System.out.println(Test.c);
        System.out.println(Test.d);
    }
    static void m2()
    {
        Test t = new Test();
        System.out.println(t.a);
        System.out.println(t.b);
        System.out.println((t.c));
        System.out.println((t.d));
     }

   public static void main(String[] args) {
        Test t=new Test();
        t.m1();
        t.m2();



    }
}
