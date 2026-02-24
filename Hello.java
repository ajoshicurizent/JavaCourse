class Hello {
    public static void main(String[] args) {
        int i = 90000;
        int j = 43000;
        int result = (i + j)*24;
        int num1= 56;
        byte b= 127;
        short sh= 32767;
        long l= 123456789L;
        float f = 6.5f;
        char c= 'A'; 
        boolean bool = true; 
        char c1 = 'a';
        c1++;
        System.out.println("The character is: " + c1);
        System.out.println("Hello, World!");
        System.out.println("The sum of " + i + " and " + j + " is: " + result);
        System.out.println("The float value is: " + f);
        System.out.println("The character is: " + c);
        System.out.println("The boolean value is: " + b);
        System.out.println("The integer value is: " + num1);
        System.out.println("The byte value is: " + b);
        System.out.println("The short value is: " + sh);
        System.out.println("The boolean value is: " + bool);
        System.out.println("The long value is: " + l);
        int x = 258;
        byte y = (byte) x;
        System.out.println("The byte value is: " + y);

        float f1= 3.14f;
        int i1 = (int) f1;
        System.out.println("The integer value is: " + i1);

    //type promotion 
     byte a1= 10;
     byte a2 = 30;
     int promotion = a1 * a2;
     System.out.println("The result of type promotion is: " + promotion);
    
     int number1= 5;
     int operator = ++number1;
     System.out.println("The result of operator precedence is: " + operator);

     int x1 = 7;
     int y2= 5;
     int a3 = 5;
     int b1= 9;
        boolean result1 = x1 > y2;
        System.out.println("The result of relational operator is: " + result1);


     }
}
