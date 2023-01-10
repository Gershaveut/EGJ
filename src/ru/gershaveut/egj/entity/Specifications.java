package ru.gershaveut.egj.entity;

public class Specifications {
    protected int healthPower;
    protected int manaPower;
    protected int level;
    protected int power;
    protected int protection;
    protected int concentration;
    protected int luck;

    public Specifications(int healthPower, int manaPower,int power, int protection, int concentration, int luck) {
        this.healthPower = healthPower;
        this.manaPower = manaPower;
        this.power = power;
        this.protection = protection;
        this.concentration = concentration;
        this.luck = luck;

        updateLevel();
    }

    public int getLevel() {
        return level;
    }

    public int getHealthPower() {
        return healthPower;
    }

    public int getManaPower() {
        return manaPower;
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
        level = healthPower + manaPower + power + protection + concentration + luck;
    }

    public void setHealthPower(byte healthPower) {
        this.healthPower = healthPower;
        updateLevel();
    }

    public void setManaPower(byte manaPower) {
        this.manaPower = manaPower;
        updateLevel();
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
