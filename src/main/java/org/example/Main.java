/* package org.example;

public class Main {

    public static void printDigits(int n) {
        if (n < 10) {
            System.out.println(n);
            return;
        }

        printDigits(n / 10);
        System.out.println(n % 10);
    }

    public static void main(String[] args) {
        int number = 5481;
        printDigits(number);
    }
}

package org.example;

public class Main {

    public static int sum(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sum(arr, n - 1);
    }

    public static void main(String[] args) {

        int[] arr = {3, 2, 4, 1};

        int total = sum(arr, arr.length);
        double average = (double) total / arr.length;

        System.out.println("Average: " + average);
    }
} */

/*package org.example;

public class Main {

    public static boolean isPrime(int n, int divisor) {
        if (n <= 1) {
            return false;
        }

        if (divisor == 1) {
            return true;
        }

        if (n % divisor == 0) {
            return false;
        }

        return isPrime(n, divisor - 1);
    }

    public static void main(String[] args) {
        int n = 7;

        if (isPrime(n, n / 2)) {
            System.out.println("Prime");
        } else {
            System.out.println("Composite");
        }
    }
}


package org.example;

public class Main {

    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;

        int result = factorial(n);

        System.out.println(result);
    }
}

package org.example;

public class Main {

    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int n = 5;

        System.out.println(fibonacci(n));
    }
}

package org.example;

public class Main {

    public static int power(int a, int n) {
        if (n == 0) {
            return 1;
        }

        return a * power(a, n - 1);
    }

    public static void main(String[] args) {
        int a = 2;
        int n = 10;

        System.out.println(power(a, n));
    }
}

package org.example;

public class Main {

    public static void reversePrint(int[] arr, int index) {
        if (index < 0) {
            return;
        }

        System.out.print(arr[index] + " ");
        reversePrint(arr, index - 1);
    }

    public static void main(String[] args) {
        int[] arr = {1, 4, 6, 2};

        reversePrint(arr, arr.length - 1);
    }
}

package org.example;

public class Main {

    public static boolean isAllDigits(String s, int index) {
        if (index == s.length()) {
            return true;
        }

        if (!Character.isDigit(s.charAt(index))) {
            return false;
        }

        return isAllDigits(s, index + 1);
    }

    public static void main(String[] args) {
        String s = "123456";

        if (isAllDigits(s, 0)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}

        package org.example;

public class Main {

    public static int countLength(String s) {
        if (s.isEmpty()) {
            return 0;
        }

        return 1 + countLength(s.substring(1));
    }

    public static void main(String[] args) {
        String s = "hello";

        System.out.println(countLength(s));
    }
}

package org.example;

public class Main {

    public static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        int a = 32;
        int b = 48;

        System.out.println(gcd(a, b));
    }
}