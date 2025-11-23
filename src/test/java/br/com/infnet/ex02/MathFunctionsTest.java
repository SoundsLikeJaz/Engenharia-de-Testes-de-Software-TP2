package br.com.infnet.ex02;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;

public class MathFunctionsTest {
    @Property
    boolean dobroDeveSerIgualOuMaior(@ForAll @IntRange(max = 1_000_000) int number) {
        double result = MathFunctions.multiplyByTwo(number);

        return result >= number;
    }

    @Property
    boolean dobroDeveContinuarPar(@ForAll @IntRange(max = 1_000_000) int number) {
        double result = MathFunctions.multiplyByTwo(number);

        return number % 2 != 0 || result % 2 == 0;
    }
}
