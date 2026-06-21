class A {   
        public A()
            {   
    System.out.println("class a");
            }
        public A(int n)
            {
            System.out.println("class a with parameter: " + n);
            }
}
class B extends A {
    public B()
        {
        super();
        System.out.println("class b");
        }
    public B(int n)
        {
        this();
        System.out.println("class b with parameter: " + n);
         
}

}

public class inherit{
    public static void main(String[] args) {
        B b = new B(5);
        
    }
}