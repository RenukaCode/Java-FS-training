// public class Day1{
//     public static void main(String[] args){
//         System.out.println("Hello, World!");      // Hello world
//         int a = 10;
//         System.out.println(a);                   // 10
//     }
// }


// public class Day1{
//     public static void main(String[] args){
//         int x = 24;
//         int y = 56;
//         int z = 32;
//         System.out.println(x+y+z);                 // 112
//     }
// }


// public class Day1{
//     public static void main(String[] args){
//         byte a = -126;
//         System.out.println(a);
//         short b = -32765;
//         System.out.println(b);
//         int c = 90;
//         System.out.println(c);
//         long d = 1000000000;
//         System.out.println(d);
//         float e = 3.14f;
//         System.out.println(e);
//         double f = 3.141592653589793d;
//         System.out.println(f);
//         boolean g = true;
//         System.out.println(g);
//         char h = 'z';
//         System.out.println(h);
//     }
// }


// public class Day1{
//     public static void main(String[] args){
//         int a = 9;
//         double b = a;              // Automatic type casting: int to double
//         System.out.println(a);           // 9
//         System.out.println(b);       //9.0
//     } 
// }


// public class Day1{
//     public static void main(String[] args){
//         double b = 9.67d;              // Manual type casting: double to int
//         int a = (int) b;
//         System.out.println(a);           // 9
//         System.out.println(b);       //9.67
//     } 
// }


// public class Day1{
//     public static void main(String[] args){
//         int x =20;
//         int y = 21;
//         System.out.println(x+y);             // 41
//         System.out.println(x-y);             // -1
//         System.out.println(x*y);            // 420
//         System.out.println(x/y);            // 0
//         System.out.println(x%y);            //20
//     } 
// }


// public class Day1{
//     public static void main(String[] args){
//         int x = 2;
//         System.out.println(++x);             // 3
//         System.out.println(--x);             // 2
//     }
// }


// ARITHMETIC OPERATORS
// public class Day1{
//     public static void main(String[] args){
//         int x = 9;
//         System.out.println(x+=1);                // 10
//         System.out.println(x-=1);                // 9
//         System.out.println(x*=1);                // 9
//         System.out.println(x/=1);                // 9
//         System.out.println(x%=1);                // 0
//     }
// }



// ASSIGNMENT OPERATORS
// public class Day1{
//     public static void main(String[] args){
//         int x = 5;
//         System.out.println(x&=3);                // 1
//         System.out.println(x|=3);               // 7
//         System.out.println(x^=3);               // 6
//         System.out.println(x>>=3);              // 0
//         System.out.println(x<<=3);             // 0
//     }
// }



// // Strings and their methods
// public class Day1{
//     public static void main(String[] args){
//         String txt = "Training";
//         System.out.println(txt.length());            // 8
//         System.out.println(txt.indexOf("i"));        //3
//         System.out.println(txt.charAt(4));          // n
//         System.out.println(txt.toUpperCase());     // TRAINING
//         System.out.println(txt.toLowerCase());     // training
//         String firstName = "Logan";
//         String lastName = "Wolverine";
//         System.out.println(firstName + " " + lastName);     // Logan Wolverine
//     }
// }


// // Math functions
// public class Day1{
//     public static void main(String[] args){
//         int num = (int)(Math.random()*1001);
//         System.out.println(num);
//         System.out.println(Math.round(4.12));       // 4
//         System.out.println(Math.ceil(4.12));        // 5.0
//         System.out.println(Math.floor(4.12));       // 4.0
//     }
// }


// // if-else conditions
// public class Day1{
//     public static void main(String[] args){
//         boolean isRaining = true;
//         if(isRaining){
//             System.out.println("Bring an Umbrella");
//         }
//         else{
//             System.out.println("No need for an Umbrella");
//         }
//     }
// }


// // Even or odd nums
// public class Day1{
//     public static void main(String[] args){
//         int num = 15;
//         if(num % 2 == 0){
//             System.out.println("Even Number");
//         }
//         else{
//             System.out.println("Odd Number");
//         }
//     }
// }


// // Grades
// public class day1{
//     public static void main(String[] args){
//         int marks = 67;
//         if(marks >= 90){
//             System.out.println("Grade A");
//         }
//         else if(marks >= 80){
//             System.out.println("Grade B");
//         }
//         else if(marks >= 70){
//             System.out.println("Grade C");
//         }
//         else if(marks >= 60){
//             System.out.println("Grade D");
//         }
//         else if(marks >= 50){
//             System.out.println("Grade E");
//         }
//         else{
//             System.out.println("Grade F");
//         }
//     }
// }



// // TERNARY OPERATOR
// public class Day1{
//     public static void main(String[] args){
//         int a = 200;
//         int b = 300;
//         if(!(a>b)){
//             System.out.println("a is Not greater than b");
//         }
//     }
// }


// Locical AND
// public class Day1{
//     public static void main(String[] args){
//         int a = 111;
//         int  b = 34;
//         int c = 30;
//         if(a>b && b>c){
//             System.out.println("Both conditions are true");
//         }
//     }
// }



// // Logical OR
// public class Day1{
//     public static void main(String[] args){
//         int a = 11;
//         int  b = 34;
//         int c = 30;
//         if(a>b || b>c){
//             System.out.println("Atleast one condition is true");
//         }
//     }
// }



// // WHILE LOOP
// public class Day1{
//     public static void main(String[] args){
//         int i = 0;
//         while(i<=5){
//             System.out.println(i);
//             i++;
//         }
//     }
// }



// // Factorial of a number
// public class Day1{
//     public static void main(String[] args){
//         int fact =1;
//         int n=5;
//         while(n>0){
//             fact = fact*n;
//             n--;
//         }
//         System.out.println("Factorial of 5 : " + fact);  // 120
//     }
// }


// public class Day1{
//     public static void main(String[] args){
//         for(int i = 0; i<)
//     }
// }



// // fibonacci series
// public class Day1{
//     public static void main(String[] args){
//         int a=0, b=1, c, i, cnt=5;
//         System.out.print(a + " " + b);                        // printing 0 and 1
//         for(i=2; i<cnt; ++i){                                 // loop starts from 2 because 0 and 1 are already printed
//             c = a + b;
//             System.out.print(" " + c);                        // 0 1 1 2 3
//             a = b;
//             b = c;
//         }
//     }
// } 


// // nested for loop
// public class Day1{
//     public static void main(String[] args){
//         for(int i = 0; i<=2; i++){
//             System.out.println("Outer: " + i);
//             for(int j = 0; j <= 3; j++){
//                 System.out.println("Inner: "+ j);
//             }
//         }
//     }
// }


public class Day1{
    public static void main(String[] args){
        String[] cars = {"BMW", "Volvo", "Ford", "Audi"};
        for(String car: cars){
            System.out.println(car);
        }
    }
}