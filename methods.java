class calculator
{
    public int add(int n1, int n2, int n3) 
    {
        return n1 + n2 + n3;
    }

    public int add(int n1, int n2) 
    {
        return n1 + n2;
    }   

    public double add(double n1, int n2) 
    {
        return n1 + n2;
    }

}

public class methods 
    {
        public static void main(String[] args) 
        {
            calculator c = new calculator();
            int sum1 = c.add(0, 10, 9);
            int sum2 = c.add(5, 10);
            double sum3 = c.add(5.5, 10);
            System.out.println("Sum of 0, 9 and 10: " + sum1);
            System.out.println("Sum of 5, 10: " + sum2);
            System.out.println("Sum of 5.5 and 10: " + sum3);
        }
    }


   

    
