import java.util.Scanner;
class SimpleInterest
{
    static float calculateSI(float p, float r, float t)
    {
        float si;
        si = (p * r * t) / 100;
        return si;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        float p, r, t, si;
        System.out.print("Enter Principal: ");
        p = sc.nextFloat();
        System.out.print("Enter Rate: ");
        r = sc.nextFloat();
        System.out.print("Enter Time: ");
        t = sc.nextFloat();
        si = calculateSI(p, r, t);

        System.out.println("Simple Interest = " + si);
    }
}