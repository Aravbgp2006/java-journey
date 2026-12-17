syepackage Variables;

public class Variablesquestion {

    public static void main(String[] args) {
        int age = 21;
        String name = "arav raj";

        System.out.println("name:" + name);
        System.out.println("age:" + age);
    }
}





public class Main {
    public static void main(String[] args) {
        
        // 1. Whole numbers (Integer)
        int age = 25;
        
        // 2. Decimal numbers (Double)
        double price = 19.99;
        
        // 3. Text (String) - Notice the capital 'S' and double quotes
        String name = "Alex";
        
        // 4. Single characters (Char) - Uses single quotes
        char grade = 'A';
        
        // 5. True or False (Boolean)
        boolean isJavaFun = true;
        
        // Printing the variables to the console
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Price: $" + price);
        System.out.println("Grade: " + grade);
        System.out.println("Is Java fun? " + isJavaFun);
    }
}






// Student data
String studentName = "John Doe";
int studentID = 15;
int studentAge = 23;
float studentFee = 75.25f;
char studentGrade = 'B';

// Print variables
System.out.println("Student name: " + studentName);
System.out.println("Student id: " + studentID);
System.out.println("Student age: " + studentAge);
System.out.println("Student fee: " + studentFee);
System.out.println("Student grade: " + studentGrade);





class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 3;

        a = a + b;
        b = a - b;
        a = a - b;

        a = a * 2;
        b = b + a;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}







class Main {
    public static void main(String[] args) {
        int a = 10;
        int b = 4;

        double result1 = a / b;
        double result2 = (double) a / b;

        System.out.println(result1);
        System.out.println(result2);
    }
}




class Main {
    public static void main(String[] args) {
        int a = 5;

        System.out.println(a++);
        System.out.println(++a);
        System.out.println(a);






        
class Main {
    public static void main(String[] args) {
        int a = 10;

        a += 5;
        a *= 2;
        a -= 4;
        a /= 2;
        a %= 6;

        System.out.println(a);
    }
}
        
    }
}




class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 4;

        a += b * 2;
        b = a - b;
        a++;

        int result = a + b * 2;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("result = " + result);
    }
}








class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 4;
        int c = 2;

        int result = a + b * c;
        a += 3;
        b--;
        result = result + a - b;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("result = " + result);
    }
}




int myNum = 5;               // Integer (whole number)
float myFloatNum = 5.99f;    // Floating point number
char myLetter = 'D';         // Character
boolean myBool = true;       // Boolean
String myText = "Hello";     // String






class Main {
    public static void main(String[] args) {
        int a = 17;
        int b = 5;

        int temp = a;
        a = b;
        b = temp;

        a += 3;
        b %= a;
        b *= 2;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}



class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 2;

        int c = a++ + ++b;

        int d = a + b++;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("d = " + d);
    }
}





class Main {
    public static void main(String[] args) {

        int english = 80;
        int maths = 90;
        int physics = 75;
        int chemistry = 85;
        int computer = 95;

        int total = english + maths + physics
                    + chemistry + computer;

        double percentage = (total / 500.0) * 100;

        double average = total / 5.0;

        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage + "%");
        System.out.println("Average = " + average);
    }
}




class Main {
    public static void main(String[] args) {

        int number = 47;

        int lastDigit = number % 10;
        int firstDigit = number / 10;

        int reverse = lastDigit * 10 + firstDigit;

        System.out.println("Reverse = " + reverse);
    }
}







class Main {
    public static void main(String[] args) {

        int number = 5839;

        int lastDigit = number % 10;
        int secondLastDigit = (number / 10) % 10;

        int sum = lastDigit + secondLastDigit;

        System.out.println("Sum = " + sum);
    }
}







class Main {
    public static void main(String[] args) {

        int a = 12;
        int b = 5;
        int c = 3;

        int result = a + b * c;

        a += 4;
        b *= 2;
        c++;

        result = result + a - b + c;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("result = " + result);
    }
}



5public class Main {
    public static void main(String[] args) {

        int p1 = 250;
        int p2 = 150;
        int p3 = 100;

        int total = p1 + p2 + p3;
        int discount = 50;

        int finalBill = total - discount;

        System.out.println("Total Bill: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + finalBill);





        public class Main {
    public static void main(String[] args) {

        int java = 85;
        int c = 75;
        int maths = 90;
        int english = 80;
        int computer = 70;

        int total = java + c + maths + english + computer;

        double percentage = (total / 500.0) * 100;
        double average = total / 5.0;

        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Average: " + average);
    }
        }
    }
}




public class Main {
    public static void main(String[] args) {

        int money = 1275;

        int notes = money / 100;
        int remaining = money % 100;

        System.out.println("100 Rupee Notes: " + notes);
        System.out.println("Remaining Money: " + remaining);
    }
}



public class Main {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        int x = ++a;
        int y = b++;

        a += y;
        b += x;

        System.out.println(a);
        System.out.println(b);
        System.out.println(x);
        System.out.println(y);
    }
}


public class Main {
    public static void main(String[] args) {

        int a = 25;
        int b = 10;

        int temp = a;
        a = b;
        b = temp;

        a = a + 5;
        b = b - 3;

        int x = a / 4;
        int y = b % 6;

        System.out.println(a);
        System.out.println(b);
        System.out.println(x);
        System.out.println(y);
    }
}



public class Main {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;
        int c = 5;

        a = a + b;
        b = a - c;
        c = a + b;

        a = c - a;
        b = b + a;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}






String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};

for (int i = 0; i < cars.length; i++) {
  System.out.println(cars[i]);
}










public class Main {
    public static void main(String[] args) {

        double basicSalary = 25000;

        double hra = basicSalary * 20 / 100;
        double da = basicSalary * 10 / 100;
        double pf = basicSalary * 5 / 100;

        double finalSalary = basicSalary + hra + da - pf;

        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("PF: " + pf);
        System.out.println("Final Salary: " + finalSalary);
    }
}







public class Main {
    public static void main(String[] args) {

        double price = 2000;

        double discount = price * 10 / 100;
        double discountedPrice = price - discount;

        double gst = discountedPrice * 18 / 100;
        double finalBill = discountedPrice + gst;

        System.out.println("Original Price: " + price);
        System.out.println("Discount: " + discount);
        System.out.println("After Discount: " + discountedPrice);
        System.out.println("GST: " + gst);
        System.out.println("Final Bill: " + finalBill);
    }
}







public class Main {
    public static void main(String[] args) {

        double principal = 10000;
        double rate = 5;
        double time = 2;

        double interest = (principal * rate * time) / 100;
        double totalAmount = principal + interest;

        System.out.println("Principal: " + principal);
        System.out.println("Interest: " + interest);
        System.out.println("Total Amount: " + totalAmount);
    }
}





public class Main {
    public static void main(String[] args) {

        double principal = 10000;
        double rate = 10;
        double time = 2;

        double amount = principal *
                Math.pow(1 + rate / 100, time);

        double compoundInterest = amount - principal;

        System.out.println("Principal: " + principal);
        System.out.println("Final Amount: " + amount);
        System.out.println("Compound Interest: " + compoundInterest);
    }
}



int a = 10;
int b = 20;

a = a + b;
b = a - b;
a = a - b;

System.out.println(a);
System.out.println(b);






int age = 21;
double price = 99.50;
char grade = 'A';
String name = "Rahul";
boolean isStudent = true;





public class Main {
    public static void main(String[] args) {

        int a = 100;
        double b = a;

        System.out.println(a);
        System.out.println(b);
    }
}





public class Main {
    public static void main(String[] args) {

        double a = 99.99;
        int b = (int) a;

        System.out.println(b);
    }
}






byte a = 10;
byte b = 20;

int result = a + b;

System.out.println(result);









int age = 21;
double price = 99.50;
char grade = 'A';
String name = "Rahul";
boolean isStudent = true;





public class Main {
    public static void main(String[] args) {

        String name = "Arav";
        String city = "Jaipur";

        System.out.println(name);
        System.out.println(city);
    }
}





public class Main {
    public static void main(String[] args) {

        String name = "Arav Raj";

        System.out.println(name.contains("Arav"));
        System.out.println(name.contains("Singh"));
    }
}






public class Main {
    public static void main(String[] args) {

        String a = "Java";
        String b = "Java";

        System.out.println(a == b);
    }
}






public class Main {
    public static void main(String[] args) {

        String str = "Java";
        String reverse = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        System.out.println(reverse);





    public class Main {
    public static void main(String[] args) {

        String str = "banana";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);
            int count = 0;

            if (str.indexOf(ch) != i) {
                continue;
            }

            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == ch) {
                    count++;
                }
            }

            System.out.println(ch + " = " + count);
        }
    }
    }
    }
}



int marks1 = 80;
int marks2 = 75;
int marks3 = 90;
int marks4 = 85;
int marks5 = 70;


public class Main {
    public static void main(String[] args) {

        int[] arr = {45, 12, 78, 5, 30};

        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Smallest = " + min);








        public class Main {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 20, 40, 10};

        for (int i = 0; i < arr.length; i++) {

            boolean duplicate = false;

            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                continue;
            }

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }
        }
    }
}




public class Main {
    public static void main(String[] args) {

        int[][] arr = {
            {10, 20, 30},
            {40, 50, 60}
        };

        System.out.println(arr[0][0]);
        System.out.println(arr[1][2]);
    }
}




public class Main {

    public static void add() {
        int a = 10;
        int b = 20;

        int sum = a + b;

        System.out.println(sum);
    }

    public static void main(String[] args) {

        add();
    }
}













public class Main {

    static void hello() {
        System.out.println("Hello");
        hello();
    }

    public static void main(String[] args) {
        hello();







    class BankAccount {

    String holderName;
    double balance;

    BankAccount(String name, double amount) {

        holderName = name;
        balance = amount;
    }

    void deposit(double amount) {

        balance = balance + amount;
    }

    void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("Invalid withdrawal");
        }
    }

    void display() {

        System.out.println("Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

public class Main {

    public static void main(String[] args) {

        BankAccount account =
            new BankAccount("Arav", 5000);

        account.deposit(2000);
        account.withdraw(1000);

        account.display();
    }
}
    }
}







class Student {

    String name;
    int age;

    Student(String name, int age) {

        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name + " " + age);
    }
}

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("Arav", 21);

        s1.display();
    }
}





public class Main {

    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {

        System.out.println(add(10, 20));

        System.out.println(add(10, 20, 30));

        System.out.println(add(2.5, 3.5));
    }
}








class Student {

    String name;
    static String college = "RTU";

    Student(String n) {
        name = n;
    }

    void display() {
        System.out.println(name + " " + college);
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Rahul");
        Student s2 = new Student("Aman");

        s1.display();
        s2.display();
    }
}

