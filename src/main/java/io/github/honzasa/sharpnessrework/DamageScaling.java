package io.github.honzasa.sharpnessrework;

public final class DamageScaling {
    private DamageScaling() {}

    // Replace a positive original enchantment contribution, not the underlying hit.
    // No original contribution means the enchantment's condition did not apply.
    public static float replaceBonus(float before, float after, int level, double percent) {
        if (level <= 0 || percent < 0 || !Double.isFinite(percent)
                || !Float.isFinite(before) || !Float.isFinite(after)
                || before < 0 || after <= before) {
            return after;
        }
        double result = before * (1.0 + percent * level / 100.0);
        return (float) Math.min(result, Float.MAX_VALUE);
    }
}
