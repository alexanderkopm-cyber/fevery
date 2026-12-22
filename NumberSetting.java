package com.fever.visual.setting;

public class NumberSetting extends Setting<Double> {
    private double min;
    private double max;
    private double increment;

    public NumberSetting(String name, double defaultValue, double min, double max, double increment) {
        super(name, defaultValue);
        this.min = min;
        this.max = max;
        this.increment = increment;
    }

    public double getMin() { return min; }
    public double getMax() { return max; }
    public double getIncrement() { return increment; }

    public void setValue(double value) {
        value = Math.max(min, Math.min(max, value));
        super.setValue(value);
    }

    public void increment(boolean positive) {
        if (positive) {
            setValue(getValue() + increment);
        } else {
            setValue(getValue() - increment);
        }
    }
}
