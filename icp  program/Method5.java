import java.util.Scanner;

class Method5
{
    static float sical()
    {
        Scanner sc = new Scanner(System.in);
        float p, r, t, si;

        System.out.println("Enter principal, rate and time:");
        p = sc.nextFloat();
        r = sc.nextFloat();
        t = sc.nextFloat();

        si = (p * r * t) / 100;
        return si;
    }

    public static void main(String args[])
    {
        float result;
        result = sical();
        System.out.println("Simple Interest = " + result);
    }
}