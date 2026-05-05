package Main;

import java.util.Scanner;

class OutOfRangeException extends Exception {
    private static final long serialVersionUID = 1L;
    public OutOfRangeException() { super("OutOfRangeException"); }
}

class AddZeroException extends Exception {
    private static final long serialVersionUID = 1L;
    public AddZeroException() { super("AddZeroException"); }
}

class SubtractZeroException extends Exception {
    private static final long serialVersionUID = 1L;
    public SubtractZeroException() { super("SubtractZeroException"); }
}

public class SimpleCalculator {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String s = sc.nextLine();
            try {
                calc(s);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void calc(String s) throws Exception {
        char op = s.contains("+") ? '+' : '-';
        String[] p = s.split("[+-]");
        int a = Integer.parseInt(p[0]);
        int b = Integer.parseInt(p[1]);

        if (op == '+' && (a == 0 || b == 0)) throw new AddZeroException();
        if (op == '-' && (a == 0 || b == 0)) throw new SubtractZeroException();
        if (a < 0 || a > 1000 || b < 0 || b > 1000) throw new OutOfRangeException();

        int r = op == '+' ? a + b : a - b;
        if (r < 0 || r > 1000) throw new OutOfRangeException();

        System.out.println(r);
    }
}