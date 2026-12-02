package model;

import java.math.BigDecimal;

public class Currency {

    private final String code;
    private final String name;
    private final int multiplier;
    private final BigDecimal rate;

    public Currency(String code, String name, int multiplier, BigDecimal rate) {
        this.code = code;
        this.name = name;
        this.multiplier = multiplier;
        this.rate = rate;
    }

    public String getCode()             { return code; }
    public String getName()             { return name; }
    public int getMultiplier()          { return multiplier; }
    public BigDecimal getRate()         { return rate; }

    @Override
    public String toString() {
        return code + " (huj" + name + "huj): " + multiplier + " = " + rate + " zł";
    }
}
