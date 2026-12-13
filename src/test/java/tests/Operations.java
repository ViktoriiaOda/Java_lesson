package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Operations {

    @Test
    @DisplayName("Операции над числами")
    void operationsByNumbers() {

        int a = 3;
        int b = 7;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a + b = " + (a + b));
        System.out.println("b - a = " + (b - a));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a / b = " + (a * 1.0 / b));

        if (a > b) {System.out.println("a больше b");}
        else if (a == b) {System.out.println("a равен b");}
        else if (a < b) {System.out.println("a меньше b");}

        System.out.println("(a >= b) = " + (a >= b));
        System.out.println("(a <= b) = " + (a <= b));

        System.out.println("Диапазон byte: от " + Byte.MIN_VALUE + " до " + Byte.MAX_VALUE);
        System.out.println("Диапазон short: от " + Short.MIN_VALUE + " до " + Short.MAX_VALUE);
        System.out.println("Диапазон int: от " + Integer.MIN_VALUE + " до " + Integer.MAX_VALUE);
        System.out.println("Диапазон long: от " + Long.MIN_VALUE + " до " + Long.MAX_VALUE);
        System.out.println("Диапазон float: от " + (-Float.MAX_VALUE) + " до " + Float.MAX_VALUE);
        System.out.println("Диапазон double: от " + (-Double.MAX_VALUE) + " до " + Double.MAX_VALUE);

        System.out.println("Переполнение max int: " + (Integer.MAX_VALUE + 1));
        System.out.println("Переполнение min int: " + (Integer.MIN_VALUE - 1));
    }
}
