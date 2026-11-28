package io.github.honzasa.sharpnessrework;

import static io.github.honzasa.sharpnessrework.DamageScaling.*;

public final class DamageScalingTest {
    private static Rule rule(Mode mode, double percent, double exp, int level, double cap, double damage) {
        return new Rule(mode, percent, exp, level, cap, damage);
    }
    private static void expect(double expected, double actual) {
        if (!Double.isFinite(actual) || Math.abs(expected - actual) > 0.0001)
            throw new AssertionError("Expected " + expected + ", got " + actual);
    }
    public static void main(String[] args) {
        Rule linear = rule(Mode.LINEAR, 10, 1.5, 0, 0, 0);
        expect(30, replaceBonus(20, 23, 5, linear));
        expect(40, replaceBonus(20, 25.5f, 10, linear));
        expect(20, replaceBonus(20, 20, 5, linear));
        expect(23, replaceBonus(20, 23, 5, null));
        expect(15, replaceBonus(20, 15, 5, linear));
        expect(0, replaceBonus(0, 3, 5, linear));
        expect(20, replaceBonus(20, 23, 5, rule(Mode.LINEAR, 0, 1, 0, 0, 0)));
        expect(0.61051, bonusFraction(5, rule(Mode.COMPOUND, 10, 1, 0, 0, 0)));
        expect(2.5, bonusFraction(5, rule(Mode.POWER, 10, 2, 0, 0, 0)));
        expect(0.3, bonusFraction(7, rule(Mode.DIMINISHING, 10, 1, 0, 0, 0)));
        expect(0.5, bonusFraction(100, rule(Mode.LINEAR, 10, 1, 5, 0, 0)));
        expect(2.0, bonusFraction(100, rule(Mode.COMPOUND, 10, 1, 0, 200, 0)));
        expect(27, replaceBonus(20, 23, 100, rule(Mode.LINEAR, 10, 1, 0, 0, 7)));
        expect(25, replaceBonus(20, 23, 100, rule(Mode.COMPOUND, 10, 1, 5, 25, 7)));
        expect(Float.MAX_VALUE, replaceBonus(20, 23, Integer.MAX_VALUE, rule(Mode.COMPOUND, 1000, 1, 0, 0, 0)));
        for (Mode mode : Mode.values()) expect(0.1, bonusFraction(1, rule(mode, 10, 1.5, 0, 0, 0)));
        System.out.println("SCALING_TESTS_OK");
    }
}
