package io.github.honzasa.sharpnessrework;

public final class DamageScalingTest {
    private static void expect(float expected, float actual) {
        if (Math.abs(expected - actual) > 0.0001f || !Float.isFinite(actual)) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }
    public static void main(String[] args) {
        expect(30f, DamageScaling.replaceBonus(20f, 23f, 5, 10));
        expect(40f, DamageScaling.replaceBonus(20f, 25.5f, 10, 10));
        expect(40f, DamageScaling.replaceBonus(20f, 32.5f, 5, 20));
        expect(45f, DamageScaling.replaceBonus(20f, 23f, 5, 25));
        expect(20f, DamageScaling.replaceBonus(20f, 20f, 5, 20));
        expect(23f, DamageScaling.replaceBonus(20f, 23f, 5, -1));
        expect(20f, DamageScaling.replaceBonus(20f, 23f, 5, 0));
        expect(23f, DamageScaling.replaceBonus(20f, 23f, 0, 10));
        expect(15f, DamageScaling.replaceBonus(20f, 15f, 5, 10));
        expect(0f, DamageScaling.replaceBonus(0f, 3f, 5, 10));
        System.out.println("SCALING_TESTS_OK");
    }
}
