assginment opeator
_____________________
varaible=constant/expression/variable

int a;
a=10;

10=a;  error
10=20;  error
a+b=30;  error


int a;
System.out.println(a);

o/p: error
not initlize


int a;
a=10;
System.out.println(a);

o/p:
10



int a;
System.out.println("hi");


o/p:
hi


int a=5,b;
b=a;
System.out.print(a+" "+b);

o/p:
5  5

int a=5,b=10;
System.out.print(a+" "+b);


o/p:
5 10

int a=5;
a=7;
sop(a);

o/p:




int a=5,b=10;
a=b;
System.out.print(a+" "+b);

o/p:
10 10

int a=5,b=10;
b=a;
System.out.print(a+" "+b);

o/p:
5 5

swapping two nos   using 3rd variable

____________________

int a=5,b=8,temp;
System.out.println("before swpping a="+a);
System.out.println("before swpping b="+b);
temp=b;
b=a;
a=temp;
System.out.println("after swpping a="+a);
System.out.println("after swpping b="+b);



swapping two nos without  using 3rd variable
______________________________________________
int a=5,b=8;
System.out.println("before swpping a="+a);
System.out.println("before swpping b="+b);
a=a+b;
b=a-b;
a=a-b;
System.out.println("after swpping a="+a);
System.out.println("after swpping b="+b);


a=a+b;
b=a-b;
a=a-b;
or
a=a*b;
b=a/b;
a=a/b;
or
a=a^b;
b=a^b;
a=a^b;


or

a=(a+b)-(b=a);


swapping three nos   using 4th variable l to r

____________________

int a=5,b=8,c=6,temp;
System.out.println("before swpping a="+a);
System.out.println("before swpping b="+b);
System.out.println("before swpping c="+c);
temp=c;
c=b;
b=a;
a=temp;
System.out.println("after swpping a="+a);
System.out.println("after swpping b="+b);
System.out.println("after swpping c="+c);



without third variable
_____________________



a=a+b+c;
b=a-b-c;
c=a-b-c;
a=a-b-c;




int a=5,b=10;
a=b;
System.out.print(a+" "+b);



int a=5;
double b=10;
a=b;
System.out.print(a+" "+b);

o/p:
error
incompatible types: possible lossy conversion from double to int

int a=5;
double b=10;
b=a;
System.out.print(a+" "+b);

o/p:
5  5.0



class Test20
{
	public static void main(String arg[])
	{
       byte a=5;
       int b=7;
       b=a;
			System.out.print(a+" "+b);
	   }
}

o/p:
5 5

class Test20
{
	public static void main(String arg[])
	{
       int a=5;
       byte b=7;
       b=a;
			System.out.print(a+" "+b);
	   }
}

o/p:
error
Test20.java:7: error: incompatible types: possible lossy conversion from int to byte
       b=a;
         ^
1 error


class Test20
{
	public static void main(String arg[])
	{
       int a=5,b=7,c=2;
       boolean d;
       c=a+b;
       b=c/3;
       a=b+c;
       ++a;
       --b;
       d=c>b;
       System.out.println(a+" "+b+" "+c+" "+d);

	   }
}


o/p:
17 3 12 true



class Test20
{
	public static void main(String arg[])
	{
       int a=57,b=10,c=3;
       boolean d;
       c=a+b;
       b=c/3;
       a=a/10+c;
       c=a%3+b;
       ++a;
       --b;
       a=a+b;
       d=c>b+a;
       System.out.println(a+" "+b+" "+c+" "+d);

	   }
}


o/p:
94 21 22 false


ascii(c langunage)   unicode  (java)
___________________
'A'  =65
B   =66

Z    =90

a=  97
b=98
z =122

0 =48
1=49
9 =57

' '=32


#wap check char is upper case  using nested if


import java.util.Scanner;
class Test20
{
	public static void main(String arg[])
	{
      Scanner sc=new Scanner(System.in);
      System.out.println("enter a char ");
      char ch=sc.next().charAt(0);
      if(ch>='A')
      {
      	  if(ch<='Z')
      	  {
      	  	  System.out.println("upper case ");
      	  }
      }

	   }
}


o/p:
C:\Users\LENOVO\OneDrive\Desktop\Pratikshya java>java Test20
enter a char
5

C:\Users\LENOVO\OneDrive\Desktop\Pratikshya java>java Test20
enter a char
b

C:\Users\LENOVO\OneDrive\Desktop\Pratikshya java>java Test20
enter a char
B
upper case

or

import java.util.Scanner;
class Test20
{
	public static void main(String arg[])
	{
      Scanner sc=new Scanner(System.in);
      System.out.println("enter a char ");
      char ch=sc.next().charAt(0);
      if(ch>=65)
      {
      	  if(ch<=90)
      	  {
      	  	  System.out.println("upper case ");
      	  }
      }

	   }
}


logical or short  circut operator
___________________________________

combine two relation operator 

||     logical or

&&    logical and

!




||
op1    op2      resulet
true   true     true
true   false     true
false  true      true
false  false       false

if first operand is true  second operand not checking.
if first operand is false  second operand must checking.

sop(true || false);    //true

sop(3 || 5);    // error  

sop(3>2 || 5>7);    // true

sop(3<2  ||  5>7);   //false

sop(3<2  ||  5<7);   true


class Test
{
    public static void main(String arg[])
    {
       int a=3,b=5;
       System.out.println(++a>2 || ++b>2); //
       System.out.println(a+" "+b);
    }
}

o/p:
true
4 5




class Test
{
    public static void main(String arg[])
    {
       int a=3,b=5;
       System.out.println(++a<2 || ++b>2); 
       System.out.println(a+" "+b);
    }
}

o/p:
true
4 6




&&
op1    op2      resulet
true   true     true
true   false     false
false  true      false
false  false       false

if first operand is true  second operand must checking.
if first operand is false  second operand not checking.

sop(true && false);    //false

sop(3 && 5);    // error  

sop(3>2 && 5>7);    // false

sop(3<2  &&  5>7);   //false

sop(3<2  &&  5<7);   //false
sop(3>2 &&  5<7); //true


class Test
{
    public static void main(String arg[])
    {
       int a=3,b=5;
       System.out.println(++a>2 && ++b>2); //
       System.out.println(a+" "+b);
    }
}

o/p:
true
4 6




class Test
{
    public static void main(String arg[])
    {
       int a=3,b=5;
       System.out.println(++a>2 && ++b<2); 
       System.out.println(a+" "+b);
    }
}

o/p:
false
4 6


!
____


operand  resulet

true      false
false      true



nested if 
___________

if(condtion1)
{
    
    if(condtion2)
    {
          job execute;
    }
}


nested if and mult if differnet

//wap take a number from keyboad check no is  2 digit number using nested if

import java.util.Scanner;
class Test
{
    public static void main(String arg[])
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number ");
        int no=sc.nextInt();
        if(no>9)
        {
             if(no<100)
             {
                 System.out.println("2 digit number ");
             }
        }
    }
}


nested if convert to single if  using  && operator


//wap take a number from keyboad check no is  2 digit number using nested if

import java.util.Scanner;
class Test
{
    public static void main(String arg[])
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number ");
        int no=sc.nextInt();
        if(no>9 &&no<100)
             {
                 System.out.println("2 digit number ");
             }
        
    }
}






//wap take a number from keyboad check no is  2 digit number using nested if

import java.util.Scanner;
class Test
{
    public static void main(String arg[])
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number ");
        int no=sc.nextInt();
        //convert -ve to +ve
        if(no<0)
        {
            no=-no;
        }
        //check 2 digit no
        if(no>9 &&no<100)
             {
                 System.out.println("2 digit number ");
             }
        
    }
}




'A'  65
'B'  66

'Z'   90


'a'   97
'b'   98

'z'   122


'0'   48

//wap take char from keyboad check char is upper case
import java.util.Scanner;
class Test
{
    public static void main(String arg[])
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("enter a char ");
        char ch=sc.next().charAt(0);
        if(ch>='A')
        {
            if(ch<='Z')
            {
                System.out.println("upper case");
            }
        }
        
    }
}







or




//wap take char from keyboad check char is upper case
import java.util.Scanner;
class Test
{
    public static void main(String arg[])
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("enter a char ");
        char ch=sc.next().charAt(0);
        if(ch>='A' &&ch<='Z')
            {
                System.out.println("upper case");
            }  
    }
}