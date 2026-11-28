package io.github.honzasa.sharpnessrework;

public final class DamageScaling {
    public enum Mode { LINEAR, COMPOUND, POWER, DIMINISHING }

    // All caps use zero for unlimited. Absolute caps constrain the added
    // bonus, never lower the incoming damage from the weapon or other effects.
    public record Rule(Mode mode, double percent, double exponent,
                       int maxScalingLevel, double maxBonusPercent, double maxBonusDamage) {}

    private DamageScaling() {}

    public static double bonusFraction(int level, Rule rule) {
        if (level <= 0 || rule == null || rule.percent() <= 0.0) return 0.0;
        int n = rule.maxScalingLevel() > 0 ? Math.min(level, rule.maxScalingLevel()) : level;
        double rate = rule.percent() / 100.0;
        double bonus = switch (rule.mode()) {
            case LINEAR -> rate * n;
            case COMPOUND -> Math.expm1(n * Math.log1p(rate));
            case POWER -> rate * Math.pow(n, rule.exponent());
            case DIMINISHING -> rate * Math.log1p(n) / Math.log(2.0);
        };
        if (rule.maxBonusPercent() > 0.0) bonus = Math.min(bonus, rule.maxBonusPercent() / 100.0);
        // Keep calculations and tooltip formatting finite even for very high levels.
        return Math.max(0.0, Math.min(bonus, Float.MAX_VALUE));
    }

    public static float replaceBonus(float before, float after, int level, Rule rule) {
        if (rule == null || level <= 0 || !Float.isFinite(before)
                || !Float.isFinite(after) || before < 0 || after <= before) return after;
        double bonus = (double) before * bonusFraction(level, rule);
        if (rule.maxBonusDamage() > 0.0) bonus = Math.min(bonus, rule.maxBonusDamage());
        return (float) Math.min(before + bonus, Float.MAX_VALUE);
    }
}
