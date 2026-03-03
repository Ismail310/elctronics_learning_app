package com.applov.electronica.Models;

public class PinDetail {

    private int pinNumber;
    private String pinName;
    private String pinFunction;
    private String voltage;

    public PinDetail(int pinNumber, String pinName, String pinFunction, String voltage) {
        this.pinNumber = pinNumber;
        this.pinName = pinName;
        this.pinFunction = pinFunction;
        this.voltage = voltage;
    }

    public int getPinNumber() {
        return pinNumber;
    }

    public void setPinNumber(int pinNumber) {
        this.pinNumber = pinNumber;
    }

    public String getPinName() {
        return pinName;
    }

    public void setPinName(String pinName) {
        this.pinName = pinName;
    }

    public String getPinFunction() {
        return pinFunction;
    }

    public void setPinFunction(String pinFunction) {
        this.pinFunction = pinFunction;
    }

    public String getVoltage() {
        return voltage;
    }

    public void setVoltage(String voltage) {
        this.voltage = voltage;
    }

}
