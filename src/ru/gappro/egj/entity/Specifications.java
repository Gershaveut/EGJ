package ru.gappro.egj.entity;

public class Specifications {
    protected int level;
    protected int power;
    protected int protection;
    protected int concentration;
    protected int luck;

    public Specifications(int power, int protection, int concentration, int luck) {
        this.power = power;
        this.protection = protection;
        this.concentration = concentration;
        this.luck = luck;

        updateLevel();
    }

    public int getLevel() {
        return level;
    }

    public int getPower() {
        return power;
    }

    public int getProtection() {
        return protection;
    }

    public int getConcentration() {
        return concentration;
    }

    public int getLuck() {
        return luck;
    }

    private void updateLevel() {
        level = power + protection + concentration + luck;
    }

    public void setPower(byte power) {
        this.power = power;
        updateLevel();
    }

    public void setProtection(byte protection) {
        this.protection = protection;
        updateLevel();
    }

    public void setConcentration(byte concentration) {
        this.concentration = concentration;
        updateLevel();
    }

    public void setLuck(byte luck) {
        this.luck = luck;
        updateLevel();
    }
}
