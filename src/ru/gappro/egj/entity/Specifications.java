package ru.gappro.egj.entity;

public class Specifications {
    protected int level;
    protected byte power;
    protected byte protection;
    protected byte concentration;
    protected byte luck;

    public Specifications(byte power, byte protection, byte concentration, byte luck) {
        this.power = power;
        this.protection = protection;
        this.concentration = concentration;
        this.luck = luck;

        updateLevel();
    }

    public int getLevel() {
        return level;
    }

    public byte getPower() {
        return power;
    }

    public byte getProtection() {
        return protection;
    }

    public byte getConcentration() {
        return concentration;
    }

    public byte getLuck() {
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
