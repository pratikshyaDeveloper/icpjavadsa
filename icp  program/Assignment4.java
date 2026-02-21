 1.  Write a Java Program to check whether a number is divisible by 9. Use while loop. 
 
Rule: An integer n is divisible by 9 if the sum of its digits is divisible by 9.  Use this 
concept in your program to determine whether or not the number is divisible by 9.  
 
Test it on the following numbers:  
n = 123456  
n = 154368  
n = 621594  
 
Hint: Use the % operator to get each digit; then use / operator to remove the digit.  
 
Sample run1:  
Enter a number: 154368  
The number 154368 is divisible by 9.  
 
Sample run2:  
Enter a number: 123456  
The number 123456 is not divisible by 9. 
 

2.  Write a Java Program to print the following output using for loop. Where, input is the 
number of rows in output pattern.  
 
For input, N = 4. 
1 
121 
1213121 
121312141213121 
 
Sample run:  
Enter number of rows: 5 
1 
121 
1213121 
121312141213121 
12131214121312151213121413121213121 
 
 
3.  Write a Java program using a do-while loop to repeatedly ask the user to enter a 
number, and display whether it is even or odd. 
 
The program should stop when the user enters 0. 
 
Sample run:  
Enter a number (0 to stop): 5 
5 is an odd number. 
 
 
Enter a number (0 to stop): 12 
12 is an even number. 
 
Enter a number (0 to stop): 0 
Program terminated. 
 
4.  Write a Java program that generates a random integer number between 1 and 10. 
 
The program should repeatedly ask the user to guess the number until the correct guess 
is made. 
 
• If the user’s guess is greater than the random number, display the message: 
"Too high, try again." 
• If the user’s guess is less than the random number, display the message: 
"Too low, try again." 
• If the user guesses correctly, display the message: 
"Good guess!" 
 
The program must use a do-while loop to continue prompting the user until the correct 
number is guessed. 
 
Sample run:  
Guess the number between 1 and 10! 
Enter your guess: 7 
Too high, try again. 
Enter your guess: 3 
Too low, try again. 
Enter your guess: 5 
Good guess! 
 
 
  5. Write a Java Program that gets three integer numbers from the user. Count from the 
first number to the second number increments by the third number.  Use for loop to do 
it.  
 
Also, display the sum of numbers displayed between the first number and second 
number.  
 
Sample run:  
Enter first number: 4  
Enter second number: 13  
Enter third number: 3  
4   7    10    13  
The sum of number displayed is 34 
 

 6. Write a Java Program that takes an integer as input and reverses its digits using a 
while loop. 
After reversing, the program should check whether the number is a palindrome. 
 
A palindrome number is one that remains the same when its digits are reversed. 
For example, 121 and 1221 are palindrome numbers, but 123 is not. 
 
Sample run:  
Enter a number: 121 
Reversed number: 121 
121 is a palindrome. 
 
Enter a number: 345 
Reversed number: 543 
345 is not a palindrome. 
 
7. Write a Java Program to display the multiplication table of a number entered by the 
user. 
The program should use three different types of loops to print the table in parts as 
follows: 
• Use a for loop to print the table from 1 to 3 
• Use a while loop to print the table from 4 to 6 
• Use a do-while loop to print the table from 7 to 10 
 
Sample run:  
Enter a number: 5 
 
Using for loop (1 to 3): 
5 x 1 = 5 
5 x 2 = 10 
5 x 3 = 15 
 
Using while loop (4 to 6): 
5 x 4 = 20 
5 x 5 = 25 
5 x 6 = 30 
 
Using do-while loop (7 to 10): 
5 x 7 = 35 
5 x 8 = 40 
5 x 9 = 45 
5 x 10 = 50 
 
 
8. Write a Java Program that finds greatest common divisor (GCD) of two numbers 
using Euclid's algorithm, which is an iterative computation based on the following 
observation:  
If y divides x, the GCD of x and y is y; otherwise, the GCD of x and y is same as GCD 
of x % y and y.  
 
Sample run:  
Enter the first number: 56  
Enter the second number: 98  
GCD of 56 and 98 is 14. 
 
 
9. Write the Java Program to check whether a number is a “Niven number” or not.  
 
A number is called as the Niven number if the number is divisible by its sum.  
 
Example: 18 is a Niven number.  
Sum of the digit of 18 = (1+8) = 9 
18 is divisible by 9 
 
Sample run:  
Enter a number: 18 
18 is a Niven number. 
  
Enter a number: 21 
21 is not a Niven number. 
 

10. Write a Java Program to take an integer input from the user and print the input by 
removing all zeros.  
Example:  
Input = 10200 then Output = 12.  
 
Sample run:  
Enter an integer number: 10203040  
After removing 0 from number 10203040, the new number is 
1234. 
 

HOME ASSIGNMENT 
11. Write a Java Program to check if a number is perfect number or not.  
Hints: A number N is called perfect number, if the sum of factors except N as a factor 
is equals to the number N.  
Example: N = 28 is a perfect number as (1 + 2 + 4 + 7 + 14 = 28.)  
 
Sample run:  
Enter a number: 496  
496 is a perfect number.  
 
Enter a number: 490  
490 is not a perfect number. 
CO4 
12.  Write a Java program that accepts two numbers from the user — a base and an 
exponent. 
The program should calculate the result of raising the base to the power of the exponent 
(i.e., base Exponent) without using any built-in power functions such as Math.pow(). 
 
Use a loop to perform the repeated multiplication. 
 
Sample run:  
Enter the base: 5  
Enter the power: 4  
5 to the power 4 is: 625 
 
CO3 
13. Write a Java program to find the sum of all natural numbers within a given range 
that are multiples of 3 or 5. 
 
For example, if we list all the natural numbers below 10 that are multiples of 3 or 5, 
we get 3, 5, 6, and 9. 
 
The sum of these multiples is 23. 
Your program should accept a positive integer N as input and display the sum of all the 
multiples of 3 or 5 below N. 
 
Sample run:  
Enter the range (N): 10 
The sum of all multiples of 3 or 5 below 10 is: 23 
 
Enter the range (N): 1000 
The sum of all multiples of 3 or 5 below 1000 is: 233168 
 
CO4 
14. Write a Java Program to print the sum of all even numbers and the product of all odd 
numbers from 1 to N.  
Where, N is the input to the program.  
Example:  
For input, N = 10  
Sum of all even numbers = 2 + 4 + 6 + 8 + 10 = 30  
Product of all odd numbers = 1 * 3 * 5 * 7 * 9 = 945 
 
Sample run:  
Enter the value of N: 10 
Sum of all even numbers = 30 
Product of all odd numbers = 945 
 
CO3 
15. Write a Java Program to find the difference between the sum of the squares of the first 
one hundred natural numbers and the square of the sum. 
 
Example:   
The sum of the squares of the first ten natural numbers is, 12 + 22 + ... + 102 = 385  
The square of the sum of the first ten natural numbers is, (1 + 2 + ... + 10)2 = 552 = 3025  
Hence the difference between the sum of the squares of the first ten natural numbers 
and the square of the sum is 3025 − 385 = 2640. 
 
Sample run:  
Sum of squares of first 100 natural numbers = 338350 
Square of the sum of first 100 natural numbers = 25502500 
Difference = 25164150